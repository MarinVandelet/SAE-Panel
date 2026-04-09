import { useEffect, useMemo, useState } from "react";
import {
  ArrowUpDown,
  BarChart3,
  Eye,
  FolderKanban,
  GalleryHorizontal,
  ImagePlus,
  LayoutDashboard,
  ListFilter,
  ListOrdered,
  Medal,
} from "lucide-react";

const API_BASE = "/api/saes";
const sortOptions = [
  { value: "createdAt", label: "Plus recentes" },
  { value: "title", label: "Titre" },
  { value: "semester", label: "Semestre" },
  { value: "yearLevel", label: "Annee" },
  { value: "note", label: "Note" },
  { value: "startDate", label: "Date de debut" },
];
const yearOptions = [
  { value: "", label: "Toutes" },
  { value: "MMI2", label: "MMI2" },
  { value: "MMI3", label: "MMI3" },
];
const semesterOptions = [{ value: "", label: "Tous" }, ...Array.from({ length: 6 }, (_, i) => ({ value: String(i + 1), label: `S${i + 1}` }))];
const navItems = [
  { key: "dashboard", label: "Dashboard", icon: LayoutDashboard },
  { key: "projects", label: "SAE", icon: FolderKanban },
  { key: "ranking", label: "Classement", icon: Medal },
  { key: "gallery", label: "Galerie", icon: GalleryHorizontal },
  { key: "create", label: "Creation", icon: "+" },
];
const initialFormState = {
  code: "", title: "", summary: "", yearLevel: "MMI3", semester: 5, startDate: "", endDate: "",
  noteObtained: "", successRate: "", relatedUnit: "", saeSiteUrl: "", productionUrl: "",
  competences: "", humanResources: "",
  authors: [{ firstName: "", lastName: "", groupName: "" }, { firstName: "", lastName: "", groupName: "" }],
  illustrations: [{ label: "", imageUrl: "" }],
};

function App() {
  const [activeView, setActiveView] = useState("dashboard");
  const [filters, setFilters] = useState({ yearLevel: "", semester: "", sortBy: "createdAt", direction: "desc" });
  const [projects, setProjects] = useState([]);
  const [ranking, setRanking] = useState([]);
  const [gallery, setGallery] = useState([]);
  const [selectedId, setSelectedId] = useState(null);
  const [selectedProject, setSelectedProject] = useState(null);
  const [loadingProjects, setLoadingProjects] = useState(true);
  const [loadingDetail, setLoadingDetail] = useState(false);
  const [dashboardError, setDashboardError] = useState("");
  const [formState, setFormState] = useState(initialFormState);
  const [submitState, setSubmitState] = useState({ pending: false, message: "", type: "" });

  useEffect(() => { void loadDashboard(); }, [filters]);
  useEffect(() => { if (!selectedId) { setSelectedProject(null); return; } void loadProjectDetail(selectedId); }, [selectedId]);

  const stats = useMemo(() => {
    if (!projects.length) return [{ label: "SAE", value: "0" }, { label: "Note moyenne", value: "--" }, { label: "Reussite moyenne", value: "--" }, { label: "Images", value: "0" }];
    const averageNote = projects.reduce((t, p) => t + Number(p.noteObtained), 0) / projects.length;
    const averageSuccess = projects.reduce((t, p) => t + Number(p.successRate), 0) / projects.length;
    return [
      { label: "SAE", value: String(projects.length) },
      { label: "Note moyenne", value: formatNote(averageNote) },
      { label: "Reussite moyenne", value: `${Math.round(averageSuccess)}%` },
      { label: "Images", value: String(gallery.length) },
    ];
  }, [gallery.length, projects]);

  async function loadDashboard() {
    setLoadingProjects(true);
    setDashboardError("");
    const params = new URLSearchParams();
    if (filters.yearLevel) params.set("yearLevel", filters.yearLevel);
    if (filters.semester) params.set("semester", filters.semester);
    params.set("sortBy", filters.sortBy);
    params.set("direction", filters.direction);
    try {
      const [projectsResponse, rankingResponse, galleryResponse] = await Promise.all([
        fetch(`${API_BASE}?${params.toString()}`), fetch(`${API_BASE}/ranking`), fetch(`${API_BASE}/gallery`)
      ]);
      if (!projectsResponse.ok || !rankingResponse.ok || !galleryResponse.ok) throw new Error("Impossible de joindre le backend.");
      const [projectsData, rankingData, galleryData] = await Promise.all([projectsResponse.json(), rankingResponse.json(), galleryResponse.json()]);
      setProjects(projectsData); setRanking(rankingData); setGallery(galleryData);
      setSelectedId((currentId) => currentId && projectsData.some((project) => project.id === currentId) ? currentId : projectsData[0]?.id ?? null);
    } catch (error) {
      setDashboardError(error.message || "Erreur de chargement."); setProjects([]); setRanking([]); setGallery([]); setSelectedId(null);
    } finally { setLoadingProjects(false); }
  }

  async function loadProjectDetail(projectId) {
    setLoadingDetail(true);
    try {
      const response = await fetch(`${API_BASE}/${projectId}`);
      if (!response.ok) throw new Error("Impossible de charger le detail.");
      setSelectedProject(await response.json());
    } catch (error) {
      setSelectedProject(null); setDashboardError(error.message || "Impossible de charger le détail.");
    } finally { setLoadingDetail(false); }
  }

  function handleFilterChange(event) {
    const { name, value } = event.target;
    setFilters((current) => ({ ...current, [name]: value }));
  }

  function updateFormField(event) {
    const { name, value } = event.target;
    setFormState((current) => ({ ...current, [name]: value }));
  }

  function updateListItem(listName, index, field, value) {
    setFormState((current) => ({ ...current, [listName]: current[listName].map((item, i) => i === index ? { ...item, [field]: value } : item) }));
  }

  function addRow(listName, template) {
    setFormState((current) => ({ ...current, [listName]: [...current[listName], template] }));
  }

  function removeRow(listName, index) {
    setFormState((current) => current[listName].length <= 1 ? current : { ...current, [listName]: current[listName].filter((_, i) => i !== index) });
  }

  async function handleSubmit(event) {
    event.preventDefault();
    setSubmitState({ pending: true, message: "", type: "" });
    const payload = {
      ...formState,
      semester: Number(formState.semester),
      noteObtained: Number(formState.noteObtained),
      successRate: Number(formState.successRate),
      competences: parseTextareaList(formState.competences),
      humanResources: parseTextareaList(formState.humanResources),
      authors: formState.authors.filter(hasRequiredAuthorFields),
      illustrations: formState.illustrations.filter(hasRequiredIllustrationFields),
    };
    try {
      const response = await fetch(API_BASE, { method: "POST", headers: { "Content-Type": "application/json" }, body: JSON.stringify(payload) });
      const responseBody = await response.json().catch(() => ({}));
      if (!response.ok) throw new Error(extractApiError(responseBody));
      setFormState(initialFormState);
      setSubmitState({ pending: false, message: `SAE ${responseBody.code} ajoutée avec succès.`, type: "success" });
      await loadDashboard();
      setSelectedId(responseBody.id);
      setActiveView("projects");
    } catch (error) {
      setSubmitState({ pending: false, message: error.message || "Erreur lors de l'enregistrement.", type: "error" });
    }
  }

  return (
    <div className="admin-layout">
      <aside className="sidebar">
        <div className="sidebar__brand"><div className="brand-mark"><img src="/logouniv.png" alt="Logo universite" /></div><div><strong>Admin Panel</strong><span>SAE MMI</span></div></div>
        <nav className="sidebar__nav">
          {navItems.map((item) => (
            <button type="button" key={item.key} className={`nav-item ${activeView === item.key ? "nav-item--active" : ""}`} onClick={() => setActiveView(item.key)}>
              <span className="nav-item__icon">{item.icon === "+" ? <span className="nav-item__plus">+</span> : <item.icon size={18} strokeWidth={2} />}</span><span>{item.label}</span>
            </button>
          ))}
        </nav>
        <div className="sidebar__footer"><span>Panel administrateur</span><small>MMI</small></div>
      </aside>

      <section className="workspace">
        <header className="workspace__topbar">
          <div><p className="breadcrumb">Dashboard / {getViewLabel(activeView)}</p><h1>Administration des SAE MMI</h1></div>
          <div className="admin-badge">SUPER ADMIN</div>
        </header>
        {dashboardError ? <div className="alert alert--error">{dashboardError}</div> : null}

        <div className="workspace__content">
          {activeView === "dashboard" && (
            <DashboardView
              stats={stats}
              filters={filters}
              projects={projects}
              ranking={ranking}
              gallery={gallery}
              selectedId={selectedId}
              selectedProject={selectedProject}
              loadingProjects={loadingProjects}
              loadingDetail={loadingDetail}
              handleFilterChange={handleFilterChange}
              setSelectedId={setSelectedId}
              setActiveView={setActiveView}
            />
          )}

          {activeView === "projects" && (
            <div className="projects-view">
              <section className="panel panel--projects-filters"><div className="panel__header"><h2><ListFilter size={18} /> Gestion des SAE</h2></div><FiltersBar filters={filters} handleFilterChange={handleFilterChange} /></section>
              <section className="projects-split">
                <section className="panel panel--projects-list"><div className="panel__header"><h2><FolderKanban size={18} /> Liste complete</h2><span className="pill">{projects.length} SAE</span></div><ProjectsList projects={projects} selectedId={selectedId} loadingProjects={loadingProjects} setSelectedId={setSelectedId} /></section>
                <section className="panel panel--projects-detail"><div className="panel__header"><h2><Eye size={18} /> Fiche detaillée</h2></div><ProjectDetail selectedProject={selectedProject} loadingDetail={loadingDetail} /></section>
              </section>
            </div>
          )}

          {activeView === "ranking" && <div className="view-grid"><section className="panel panel--scroll"><div className="panel__header"><h2><ArrowUpDown size={18} /> Classement des SAE par note</h2></div><RankingList ranking={ranking} setSelectedId={(id) => { setSelectedId(id); setActiveView("projects"); }} /></section></div>}

          {activeView === "gallery" && <div className="view-grid"><section className="panel panel--scroll"><div className="panel__header"><h2><GalleryHorizontal size={18} /> Galerie photo des SAE</h2></div><GalleryGrid gallery={gallery} setSelectedId={(id) => { setSelectedId(id); setActiveView("projects"); }} /></section></div>}

          {activeView === "create" && (
            <div className="view-grid">
              <section className="panel panel--scroll panel--form-view">
                <div className="panel__header"><h2><span className="title-plus">+</span> Creation d'une SAE</h2></div>
                <form className="form-grid" onSubmit={handleSubmit}>
                  <label><span>Code</span><input name="code" value={formState.code} onChange={updateFormField} required /></label>
                  <label><span>Titre</span><input name="title" value={formState.title} onChange={updateFormField} required /></label>
                  <label className="full"><span>Resume</span><textarea name="summary" rows="4" value={formState.summary} onChange={updateFormField} required /></label>
                  <label><span>Promo</span><select name="yearLevel" value={formState.yearLevel} onChange={updateFormField}><option value="MMI2">MMI2</option><option value="MMI3">MMI3</option></select></label>
                  <label><span>Semestre</span><input type="number" min="1" max="6" name="semester" value={formState.semester} onChange={updateFormField} required /></label>
                  <label><span>Date debut</span><input type="date" name="startDate" value={formState.startDate} onChange={updateFormField} required /></label>
                  <label><span>Date fin</span><input type="date" name="endDate" value={formState.endDate} onChange={updateFormField} required /></label>
                  <label><span>Note</span><input type="number" min="0" max="20" step="0.01" name="noteObtained" value={formState.noteObtained} onChange={updateFormField} required /></label>
                  <label><span>Taux de reussite</span><input type="number" min="0" max="100" step="0.01" name="successRate" value={formState.successRate} onChange={updateFormField} required /></label>
                  <label><span>UE / Domaine</span><input name="relatedUnit" value={formState.relatedUnit} onChange={updateFormField} required /></label>
                  <label><span>Site SAE</span><input type="url" name="saeSiteUrl" value={formState.saeSiteUrl} onChange={updateFormField} required /></label>
                  <label className="full"><span>URL productions</span><input type="url" name="productionUrl" value={formState.productionUrl} onChange={updateFormField} required /></label>
                  <label className="full"><span>Competences</span><textarea name="competences" rows="3" value={formState.competences} onChange={updateFormField} placeholder={"Une competence par ligne"} required /></label>
                  <label className="full"><span>Ressources humaines</span><textarea name="humanResources" rows="3" value={formState.humanResources} onChange={updateFormField} placeholder={"Une ressource par ligne"} required /></label>
                  <div className="full form-block">
                    <div className="form-block__header"><h3>Auteurs</h3><button type="button" className="button button--secondary" onClick={() => addRow("authors", { firstName: "", lastName: "", groupName: "" })}>Ajouter</button></div>
                    {formState.authors.map((author, index) => <div className="inline-grid" key={`author-${index}`}><input value={author.firstName} onChange={(event) => updateListItem("authors", index, "firstName", event.target.value)} placeholder="Prenom" required={index < 2} /><input value={author.lastName} onChange={(event) => updateListItem("authors", index, "lastName", event.target.value)} placeholder="Nom" required={index < 2} /><input value={author.groupName} onChange={(event) => updateListItem("authors", index, "groupName", event.target.value)} placeholder="Groupe" required={index < 2} /><button type="button" className="button button--danger" onClick={() => removeRow("authors", index)}>Retirer</button></div>)}
                  </div>
                  <div className="full form-block">
                    <div className="form-block__header"><h3>Illustrations</h3><button type="button" className="button button--secondary" onClick={() => addRow("illustrations", { label: "", imageUrl: "" })}>Ajouter</button></div>
                    {formState.illustrations.map((illustration, index) => <div className="inline-grid inline-grid--image" key={`illustration-${index}`}><input value={illustration.label} onChange={(event) => updateListItem("illustrations", index, "label", event.target.value)} placeholder="Libelle" required={index === 0} /><input type="url" value={illustration.imageUrl} onChange={(event) => updateListItem("illustrations", index, "imageUrl", event.target.value)} placeholder="https://..." required={index === 0} /><button type="button" className="button button--danger" onClick={() => removeRow("illustrations", index)}>Retirer</button></div>)}
                  </div>
                  <div className="full submit-row"><button type="submit" className="button button--primary" disabled={submitState.pending}>{submitState.pending ? "Enregistrement..." : "Enregistrer la SAE"}</button>{submitState.message ? <p className={`message message--${submitState.type}`}>{submitState.message}</p> : null}</div>
                </form>
              </section>
            </div>
          )}
        </div>
      </section>
    </div>
  );
}

function FiltersBar({ filters, handleFilterChange }) {
  return <div className="filters-grid">{[
    { label: "Promo", name: "yearLevel", options: yearOptions },
    { label: "Semestre", name: "semester", options: semesterOptions },
    { label: "Trier par", name: "sortBy", options: sortOptions },
    { label: "Ordre", name: "direction", options: [{ value: "desc", label: "Decroissant" }, { value: "asc", label: "Croissant" }] },
  ].map((field) => <label key={field.name}><span>{field.label}</span><select name={field.name} value={filters[field.name]} onChange={handleFilterChange}>{field.options.map((option) => <option key={option.value || "all"} value={option.value}>{option.label}</option>)}</select></label>)}</div>;
}

function DashboardView({
  stats,
  filters,
  projects,
  ranking,
  gallery,
  selectedId,
  selectedProject,
  loadingProjects,
  loadingDetail,
  handleFilterChange,
  setSelectedId,
  setActiveView,
}) {
  const bestProject = ranking[0];
  const latestProject = projects[0];

  return (
    <div className="dashboard-page">
      <section className="panel dashboard-banner">
        <div className="dashboard-banner__text">
          <p className="section-kicker"><BarChart3 size={14} /> Vue generale</p>
          <h2>Pilotage des SAE MMI</h2>
          <p>Une page d'accueil plus simple avec statistiques, filtres, focus projet, classement et galerie.</p>
        </div>
        <div className="dashboard-actions">
          <button type="button" className="button button--primary" onClick={() => setActiveView("create")}><ImagePlus size={16} /> Ajouter une SAE</button>
          <button type="button" className="button button--secondary" onClick={() => setActiveView("projects")}><Eye size={16} /> Voir les SAE</button>
          <button type="button" className="button button--secondary" onClick={() => setActiveView("gallery")}><GalleryHorizontal size={16} /> Voir la galerie</button>
        </div>
      </section>

      <section className="panel panel--stats">
        {stats.map((stat) => <article className="stat-card" key={stat.label}><strong>{stat.value}</strong><span>{stat.label}</span></article>)}
      </section>

      <section className="panel">
        <div className="panel__header"><h2><ListFilter size={18} /> Filtres rapides</h2></div>
        <FiltersBar filters={filters} handleFilterChange={handleFilterChange} />
      </section>

      <section className="dashboard-row dashboard-row--focus">
        <section className="panel">
          <div className="panel__header"><h2><BarChart3 size={18} /> Indicateurs</h2></div>
          <div className="dashboard-metrics dashboard-metrics--horizontal">
            <div className="metric-box"><span>Meilleure note</span><strong>{bestProject ? formatNote(bestProject.noteObtained) : "--"}</strong><small>{bestProject ? bestProject.title : "Aucune SAE"}</small></div>
            <div className="metric-box"><span>Derniere SAE visible</span><strong>{latestProject ? latestProject.code : "--"}</strong><small>{latestProject ? latestProject.title : "Aucune SAE"}</small></div>
          </div>
        </section>

        <section className="panel">
          <div className="panel__header"><h2><FolderKanban size={18} /> Focus SAE</h2><button type="button" className="ghost-link" onClick={() => setActiveView("projects")}><Eye size={15} /> Ouvrir la fiche</button></div>
          {loadingDetail ? <p className="empty">Chargement du détail...</p> : selectedProject ? (
            <div className="focus-card">
              <div className="focus-card__header">
                <div><span className="focus-code">{selectedProject.code}</span><h3>{selectedProject.title}</h3></div>
                <div className="detail-note">{formatNote(selectedProject.noteObtained)}</div>
              </div>
              <p className="focus-summary">{selectedProject.summary}</p>
              <div className="focus-grid">
                <DetailItem label="Promo" value={selectedProject.yearLevel} />
                <DetailItem label="Semestre" value={`S${selectedProject.semester}`} />
                <DetailItem label="UE / Domaine" value={selectedProject.relatedUnit} />
                <DetailItem label="Reussite" value={`${Math.round(Number(selectedProject.successRate))}%`} />
              </div>
            </div>
          ) : <p className="empty">Sélectionne une SAE dans la liste.</p>}
        </section>
      </section>

      <section className="dashboard-row">
        <section className="panel panel--dashboard-list">
          <div className="panel__header"><h2><FolderKanban size={18} /> Liste des SAE</h2><button type="button" className="ghost-link" onClick={() => setActiveView("projects")}><Eye size={15} /> Voir tout</button></div>
          <ProjectsList projects={projects} selectedId={selectedId} loadingProjects={loadingProjects} setSelectedId={setSelectedId} />
        </section>

        <section className="panel panel--dashboard-side">
          <div className="panel__header"><h2><ListOrdered size={18} /> Classement</h2><button type="button" className="ghost-link" onClick={() => setActiveView("ranking")}><Eye size={15} /> Ouvrir</button></div>
          <RankingList ranking={ranking.slice(0, 5)} setSelectedId={setSelectedId} compact />
        </section>
      </section>

      <section className="panel">
        <div className="panel__header"><h2><GalleryHorizontal size={18} /> Galerie</h2><button type="button" className="ghost-link" onClick={() => setActiveView("gallery")}><Eye size={15} /> Ouvrir</button></div>
        <GalleryGrid gallery={gallery.slice(0, 8)} setSelectedId={setSelectedId} compact />
      </section>
    </div>
  );
}

function ProjectsList({ projects, selectedId, loadingProjects, setSelectedId }) {
  if (loadingProjects) return <p className="empty">Chargement...</p>;
  if (!projects.length) return <p className="empty">Aucune SAE trouvée.</p>;
  return <div className="table-list">{projects.map((project) => <button type="button" key={project.id} className={`list-row ${selectedId === project.id ? "list-row--active" : ""}`} onClick={() => setSelectedId(project.id)}><div className="list-row__main"><strong>{project.title}</strong><span>{project.code} | {project.yearLevel} | S{project.semester}</span></div><div className="list-row__side"><span>{formatNote(project.noteObtained)}</span><small>{Math.round(Number(project.successRate))}%</small></div></button>)}</div>;
}

function ProjectDetail({ selectedProject, loadingDetail }) {
  if (loadingDetail) return <p className="empty">Chargement du détail...</p>;
  if (!selectedProject) return <p className="empty">Sélectionne une SAE dans la liste.</p>;
  return (
    <div className="detail-panel">
      <div className="detail-head"><div><h3>{selectedProject.title}</h3><p>{selectedProject.summary}</p></div><div className="detail-note">{formatNote(selectedProject.noteObtained)}</div></div>
      <div className="detail-grid"><DetailItem label="Code" value={selectedProject.code} /><DetailItem label="Promo" value={selectedProject.yearLevel} /><DetailItem label="Semestre" value={`S${selectedProject.semester}`} /><DetailItem label="Taux de reussite" value={`${Math.round(Number(selectedProject.successRate))}%`} /><DetailItem label="UE / Domaine" value={selectedProject.relatedUnit} /><DetailItem label="Periode" value={`${formatDate(selectedProject.startDate)} au ${formatDate(selectedProject.endDate)}`} /></div>
      <section className="detail-section"><h4>Compétences</h4><ul className="plain-list">{selectedProject.competences.map((item) => <li key={item}>{item}</li>)}</ul></section>
      <section className="detail-section"><h4>Ressources humaines</h4><ul className="plain-list">{selectedProject.humanResources.map((item) => <li key={item}>{item}</li>)}</ul></section>
      <section className="detail-section"><h4>Auteurs</h4><div className="simple-grid">{selectedProject.authors.map((author) => <div className="mini-card" key={author.id ?? `${author.firstName}-${author.lastName}`}><strong>{author.firstName} {author.lastName}</strong><span>{author.groupName}</span></div>)}</div></section>
      <section className="detail-section"><h4>Illustrations</h4><div className="gallery-grid">{selectedProject.illustrations.map((illustration) => <figure className="image-card" key={illustration.id ?? illustration.imageUrl}><img src={illustration.imageUrl} alt={illustration.label} /><figcaption>{illustration.label}</figcaption></figure>)}</div></section>
      <div className="actions-row"><a href={selectedProject.saeSiteUrl} target="_blank" rel="noreferrer">Site SAE</a><a href={selectedProject.productionUrl} target="_blank" rel="noreferrer">Productions</a></div>
    </div>
  );
}

function RankingList({ ranking, setSelectedId, compact = false }) {
  return <div className={`rank-list ${compact ? "rank-list--compact" : ""}`}>{ranking.map((project, index) => <button type="button" className="rank-row" key={project.id} onClick={() => setSelectedId(project.id)}><span className="rank-index">{index + 1}</span><div className="rank-content"><strong>{project.title}</strong><span>{project.yearLevel} | S{project.semester}</span></div><span className="rank-score">{formatNote(project.noteObtained)}</span></button>)}</div>;
}

function GalleryGrid({ gallery, setSelectedId, compact = false }) {
  return <div className={`gallery-grid ${compact ? "gallery-grid--compact" : ""}`}>{gallery.map((item) => <button type="button" className="gallery-item" key={item.illustrationId} onClick={() => setSelectedId(item.saeId)}><img src={item.imageUrl} alt={item.label} /><div><strong>{item.saeCode}</strong><p>{item.label}</p><span>{item.saeTitle}</span></div></button>)}</div>;
}

function DetailItem({ label, value }) {
  return <div className="detail-item"><span>{label}</span><strong>{value}</strong></div>;
}

function getViewLabel(view) {
  return navItems.find((item) => item.key === view)?.label ?? "Dashboard";
}

function parseTextareaList(text) {
  return text.split(/\n|,/).map((item) => item.trim()).filter(Boolean);
}

function hasRequiredAuthorFields(author) {
  return author.firstName.trim() && author.lastName.trim() && author.groupName.trim();
}

function hasRequiredIllustrationFields(illustration) {
  return illustration.label.trim() && illustration.imageUrl.trim();
}

function extractApiError(body) {
  if (body?.errors) return Object.values(body.errors).join(" | ");
  return body?.detail || body?.message || "La requete a ete refusee par le serveur.";
}

function formatDate(dateValue) {
  return new Intl.DateTimeFormat("fr-FR", { day: "2-digit", month: "2-digit", year: "numeric" }).format(new Date(dateValue));
}

function formatNote(value) {
  return `${Number(value).toFixed(2)}/20`;
}

export default App;
