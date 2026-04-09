# SAE Frontend MMI

![React](https://img.shields.io/badge/React-20232A?logo=react&logoColor=61DAFB)
![Vite](https://img.shields.io/badge/Vite-646CFF?logo=vite&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?logo=javascript&logoColor=black)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?logo=css3&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?logo=springboot&logoColor=white)
![H2](https://img.shields.io/badge/H2_Database-003B57?logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white)

Frontend d'administration des SAE MMI2/MMI3, réalisé pour consulter, classer, visualiser et ajouter des SAE à partir d'un backend Spring Boot.

## Auteur

Projet réalisé par **Marin Vandelet**.

## Présentation du projet

Ce projet a été conçu dans le cadre d'une SAE autour du développement d'une interface d'administration permettant de :

- consulter les SAE MMI2 et MMI3
- filtrer les SAE par année, semestre et tri
- afficher une fiche détaillée pour chaque SAE
- consulter un classement des SAE par note
- afficher une galerie des illustrations liées aux SAE
- ajouter une nouvelle SAE via un formulaire connecté au backend

Le frontend a été développé avec **Vite + React JS** dans une logique de panel administrateur, tandis que le backend repose sur **Spring Boot** avec un mode local H2 et un mode Docker/MySQL.

## Technologies utilisées

- **React** : construction de l'interface utilisateur
- **Vite** : serveur de développement et build frontend
- **JavaScript** : logique applicative
- **CSS** : mise en page et design du panel admin
- **lucide-react** : icônes de l'interface
- **Spring Boot** : API REST côté backend
- **H2** : base en mémoire en développement local
- **MySQL** : base de données utilisée avec Docker
- **Docker / Docker Compose** : orchestration backend + base + phpMyAdmin

## Fonctionnalités du frontend

- Sidebar d'administration
- Dashboard avec statistiques
- Vue de gestion des SAE
- Vue classement
- Vue galerie
- Vue de création d'une SAE
- Connexion directe avec l'API `/api/saes`
- Proxy Vite vers le backend local sur le port `8080`

## Structure du projet

```text
sae-front/
├─ public/
├─ src/
│  ├─ App.jsx
│  ├─ main.jsx
│  └─ index.css
├─ index.html
├─ package.json
├─ vite.config.js
└─ README.md
```

## Prérequis

Pour lancer le projet en local, il faut avoir :

- **Node.js** installé
- **npm** installé
- **Java 17** installé
- **Maven** ou le wrapper Maven du backend
- **Docker Desktop** si vous souhaitez lancer la version conteneurisée

## Lancement du frontend en local

Depuis le dossier `sae-front` :

```bash
npm install
npm run dev
```

Le frontend sera accessible en général sur :

```text
http://localhost:5173
```

## Lancement du backend en local

Le frontend dépend du backend situé dans :

```text
C:\Users\PC\Downloads\sae-backend
```

Depuis le dossier `sae-backend`, vous pouvez lancer le backend avec le wrapper Maven :

```bash
./mvnw spring-boot:run
```

Sous Windows PowerShell :

```powershell
.\mvnw.cmd spring-boot:run
```

Le backend sera alors accessible sur :

```text
http://localhost:8080
```

API principale :

```text
http://localhost:8080/api/saes
```

Console H2 en local :

```text
http://localhost:8080/h2-console
```

## Lancement complet en local

### Étape 1

Lancer le backend :

```powershell
cd C:\Users\PC\Downloads\sae-backend
.\mvnw.cmd spring-boot:run
```

### Étape 2

Lancer le frontend dans un autre terminal :

```powershell
cd C:\Users\PC\Downloads\sae-front
npm install
npm run dev
```

### Résultat

- Frontend : `http://localhost:5173`
- Backend : `http://localhost:8080`

## Lancement avec Docker

Le Docker Compose se trouve côté backend.

Depuis le dossier `sae-backend` :

```powershell
cd C:\Users\PC\Downloads\sae-backend
docker compose up --build
```

Services disponibles :

- API : `http://localhost:8080/api/saes`
- phpMyAdmin : `http://localhost:8082`
- MySQL : `localhost:3307`

Identifiants MySQL :

- base : `sae_backend`
- utilisateur : `sae_user`
- mot de passe : `sae_password`
- root : `root`
- mot de passe root : `root_password`

Ensuite, lancer le frontend normalement :

```powershell
cd C:\Users\PC\Downloads\sae-front
npm install
npm run dev
```

## Arrêt des services Docker

Depuis `sae-backend` :

```powershell
docker compose down
```

Pour supprimer aussi les volumes :

```powershell
docker compose down -v
```

## Endpoints utiles du backend

- `GET /api/saes`
- `GET /api/saes/{id}`
- `GET /api/saes/ranking`
- `GET /api/saes/gallery`
- `POST /api/saes`

## Build du frontend

Pour générer une version de production :

```bash
npm run build
```

Les fichiers générés se trouvent dans :

```text
sae-front/dist
```

## Notes de fonctionnement

- Le frontend utilise un proxy Vite configuré dans `vite.config.js`
- Les appels `/api/...` sont redirigés vers `http://localhost:8080`
- Le frontend ne contient pas d'authentification
- L'application est pensée comme un panel d'administration de démonstration pour les SAE

## Pages principales

- **Dashboard** : vue d'ensemble avec stats, focus SAE, classement et galerie
- **SAE** : liste complète + fiche détaillée
- **Classement** : classement global par note
- **Galerie** : visualisation des illustrations
- **Création** : formulaire d'ajout d'une SAE

## Objectif pédagogique

L'objectif du projet est de proposer une interface claire pour centraliser les SAE du BUT MMI, faciliter leur consultation, valoriser les productions étudiantes et permettre l'ajout de nouvelles SAE dans la base de données.

## Commandes utiles

### Frontend

```bash
npm install
npm run dev
npm run build
```

### Backend

```powershell
.\mvnw.cmd spring-boot:run
```

### Docker

```powershell
docker compose up --build
docker compose down
docker compose down -v
```