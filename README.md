<div align="center">

![DevOpsQuiz — Quiz Java & Pipeline CI/CD Complet](docs/assets/banner.svg)

<br/>

[![Version](https://img.shields.io/badge/Version-v1.1.0-10B981?style=for-the-badge&logo=semanticrelease&logoColor=white)](CHANGELOG.md)
[![Java](https://img.shields.io/badge/Java-21_(sans_Maven)-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](#-compilation-et-exécution-locale-sans-maven)
[![JUnit 5](https://img.shields.io/badge/JUnit_5-6%2F6_Tests_OK-25A162?style=for-the-badge&logo=junit5&logoColor=white)](#-tests-automatisés-junit-5-sans-maven)
[![Jenkins](https://img.shields.io/badge/Jenkins-Pipeline_CI%2FCD-D24939?style=for-the-badge&logo=jenkins&logoColor=white)](#-pipeline-cicd-jenkins)
[![Docker](https://img.shields.io/badge/Docker-Temurin_21_%2B_Volume-2496ED?style=for-the-badge&logo=docker&logoColor=white)](#-conteneurisation-et-exploitation-docker)
[![Ubuntu WSL](https://img.shields.io/badge/OS-Ubuntu_%2F_WSL-E95420?style=for-the-badge&logo=ubuntu&logoColor=white)](#-prérequis-et-installation-ubuntu--wsl)

<p align="center">
  <strong>Application Java en mode console industrialisée selon la chaîne DevOps complète :</strong><br/>
  <code>PLAN → CODE → BUILD → TEST → RELEASE → DEPLOY → OPERATE → MONITOR</code>
</p>

<p align="center">
  <a href="#-aperçu-et-fonctionnalités">Fonctionnalités</a> •
  <a href="#-architecture-du-projet">Architecture</a> •
  <a href="#-prérequis-et-installation-ubuntu--wsl">Installation</a> •
  <a href="#-compilation-et-exécution-locale-sans-maven">Build &amp; Run</a> •
  <a href="#-tests-automatisés-junit-5-sans-maven">Tests JUnit</a> •
  <a href="#-pipeline-cicd-jenkins">Jenkins</a> •
  <a href="#-conteneurisation-et-exploitation-docker">Docker</a> •
  <a href="#-supervision-et-analyse-dincident-monitor">Logs</a> •
  <a href="#-équipe-et-répartition">Équipe</a>
</p>

</div>

---

## 🎯 Aperçu et fonctionnalités

**DevOpsQuiz** est un quiz informatique en Java exécuté en console, conçu dans le cadre du **Mini-projet DevOps (L3 MIAGE APP)**. Il permet d'évaluer ses connaissances sur **Linux, Git/GitHub, DevOps, Jenkins et Docker**, tout en mettant en œuvre une chaîne **CI/CD reproductible sans Maven** (`javac`, JAR JUnit Platform Console Standalone, Jenkins et Docker).

![Aperçu historique de la console DevOpsQuiz et des premiers tests JUnit 5](docs/assets/console-preview.svg)

### Fonctionnalités implémentées

| Réf. | Fonctionnalité | Implémentation dans le projet |
| :---: | :--- | :--- |
| **F1** | **Banque de 50 QCM sur 5 thèmes** | `Question` et `QuestionBank` — 10 questions par thème (*Linux, Git/GitHub, DevOps, Jenkins, Docker*), 4 choix (`A` à `D`), 1 bonne réponse. |
| **F2** | **Modes Catégorie & Général** | `QuizService` — 10 questions distinctes par partie. Le mode Catégorie mélange les questions du thème choisi. Le mode Général en tire 10 dans la banque complète après mélange. |
| **F3** | **Calcul du score et bilan** | `QuizService` — 1 point par bonne réponse, affichage de la note sur 10, du pourcentage de réussite et d'un message personnalisé (`≥ 80%`, `≥ 50%`, `< 50%`). |
| **F4** | **Persistance & classement** | `ScoreManager` — Sauvegarde au format `pseudo;score;yyyy-MM-dd HH:mm` dans `data/scores.txt` (ou via `SCORES_FILE`) et affichage du Top 5. |
| **F5** | **Robustesse des saisies** | `DevOpsQuizApp` — Validation stricte du menu (`1-4`), des thèmes (`0-6`) et des réponses (`A-D`, insensible à la casse/espaces) sans arrêt brutal. |
| **CI/CD** | **Contrôles non interactifs** | Options CLI `--version` et `--check` permettant à Jenkins et Docker de valider l'application sans saisie clavier. |
| **Logs** | **Journalisation structurée** | `AppLogger` — Logs horodatés `[INFO]`, `[WARN]`, `[ERROR]` écrits dans la console (`stdout`/`stderr`) et dans `logs/devopsquiz.log`. |

<details>
<summary>📚 Voir le détail des 5 thèmes couverts par la banque de questions (50 QCM)</summary>

| Thème | Questions | Notions évaluées |
| :--- | :---: | :--- |
| **Linux** | 10 | Noyau, commandes shell, permissions, recherche de fichiers, stockage, journaux systemd, signaux |
| **Git/GitHub** | 10 | Index, clé publique SSH, SemVer, annulation, branches, récupération de références, pull requests |
| **DevOps** | 10 | CALMS, CI/CD, PaaS, infrastructure en tant que code, canari, retour arrière, métriques, secrets |
| **Jenkins** | 10 | `Jenkinsfile`, Java, statuts de build, `pollSCM`, agents, étapes, artefacts, identifiants |
| **Docker** | 10 | Images et conteneurs, ports, volumes, builds multi-étapes, contexte, tags, terminal interactif |

</details>

---

## 🗂️ Architecture du projet

```text
DevOpsQuiz/
├── src/
│   ├── main/java/devopsquiz/
│   │   ├── DevOpsQuizApp.java       # Point d'entrée, menu console, validation F5, --check & --version
│   │   ├── Question.java            # Modèle immuable d'une question QCM et vérification de réponse
│   │   ├── QuestionBank.java        # Banque de 50 QCM répartis sur 5 thèmes (F1)
│   │   ├── QuizService.java         # Sélection, mélange aléatoire (v1.1.0), score & bilan (F2, F3)
│   │   ├── ScoreManager.java        # Persistance fichier (data/scores.txt) et classement Top 5 (F4)
│   │   └── AppLogger.java           # Journalisation console + logs/devopsquiz.log (MONITOR)
│   └── test/java/devopsquiz/
│       ├── QuestionTest.java        # 3 tests JUnit 5 : bonne réponse, mauvaise réponse, saisies invalides
│       ├── QuizServiceTest.java     # 9 tests JUnit 5 : score, filtrage, tirages et unicité des énoncés
│       └── ScoreManagerTest.java    # 1 test JUnit 5 : persistance fichier dans @TempDir et classement
├── lib/
│   └── junit-platform-console-standalone.jar   # Runner JUnit 5 autonome (sans Maven)
├── data/                            # Dossier de persistance des scores (monté en volume Docker)
├── logs/                            # Journaux applicatifs (logs/devopsquiz.log)
├── docs/assets/                     # Visuels vectoriels de la documentation
├── build.sh                         # Script reproductible de compilation javac + --version + --check
├── test.sh                          # Script reproductible de compilation et exécution JUnit 5
├── Dockerfile                       # Image Docker (eclipse-temurin:21-jdk)
├── .dockerignore                    # Exclusions du contexte de build Docker
├── Jenkinsfile                      # Pipeline CI/CD déclaratif Jenkins
├── CHANGELOG.md                     # Historique des versions (v1.0.0 → v1.1.0)
└── .gitignore                       # Exclusions Git (*.class, build/, logs/*.log, data/scores.txt)
```

---

## ⚙️ Prérequis et installation (Ubuntu / WSL)

### Prérequis techniques

| Outil | Version recommandée | Rôle |
| :--- | :--- | :--- |
| **OS** | Ubuntu 22.04+ / WSL 2 Ubuntu | Environnement d'exécution Linux |
| **JDK** | OpenJDK / Eclipse Temurin **21** | Compilation (`javac`) et exécution (`java`) |
| **Git** | 2.34+ | Gestion de versions, branches et tags |
| **JUnit 5** | Console Standalone JAR | Fourni directement dans `lib/junit-platform-console-standalone.jar` |
| **Jenkins** | LTS (avec Java 21) | Orchestration du pipeline CI/CD |
| **Docker** | Engine / Docker Desktop (WSL) | Conteneurisation, volume de scores et supervision |

### 1. Installer les outils sous Ubuntu / WSL

```bash
sudo apt update
sudo apt install -y git openjdk-21-jdk
```

Vérifiez ensuite que l'environnement est prêt :

```bash
java -version
javac -version
git --version
docker --version
```

### 2. Cloner le dépôt GitHub

```bash
git clone https://github.com/PRIXOOO/DevOpsQuiz.git
cd DevOpsQuiz

# Rendre les scripts exécutables si nécessaire
chmod +x build.sh test.sh
```

> **Note sur les branches :** `main` contient les versions stables ; `develop` contient les intégrations les plus récentes (dont la journalisation `AppLogger`). Pour basculer sur `develop` : `git checkout develop`.

---

## 🔨 Compilation et exécution locale (sans Maven)

Le projet se compile **sans Maven ni Gradle**, uniquement avec `javac` et `java`, en rangeant les classes compilées dans `build/classes`.

### Méthode rapide (via `./build.sh`)

```bash
# Compile src/main/java/devopsquiz/*.java vers build/classes, puis exécute --version et --check
./build.sh

# Lancer le jeu en mode interactif
java -cp build/classes devopsquiz.DevOpsQuizApp
```

### Méthode manuelle (commandes Linux reproductibles)

```bash
# 1. Nettoyer et créer le répertoire de compilation
rm -rf build/classes && mkdir -p build/classes

# 2. Compiler les sources Java en UTF-8
javac -encoding UTF-8 -d build/classes src/main/java/devopsquiz/*.java

# 3. Vérifier la version et l'intégrité de la banque de questions (mode non interactif)
java -cp build/classes devopsquiz.DevOpsQuizApp --version
java -cp build/classes devopsquiz.DevOpsQuizApp --check

# 4. Démarrer le quiz en console
java -cp build/classes devopsquiz.DevOpsQuizApp
```

### Options CLI & variables d'environnement

| Commande / Variable | Effet | Code retour |
| :--- | :--- | :---: |
| `java -cp build/classes devopsquiz.DevOpsQuizApp` | Lance le menu principal interactif en console | `0` |
| `... devopsquiz.DevOpsQuizApp --version` | Affiche `DevOpsQuiz version 1.1.0` | `0` |
| `... devopsquiz.DevOpsQuizApp --check` | Vérifie que chacun des cinq thèmes propose au moins 10 questions | `0` (OK) / `1` (KO) |
| `SCORES_FILE=/chemin/scores.txt` | Surcharge le chemin de sauvegarde des scores (défaut : `data/scores.txt`) | — |

---

## 🧪 Tests automatisés JUnit 5 (sans Maven)

Les tests unitaires sont exécutés avec **JUnit Platform Console Standalone** (`lib/junit-platform-console-standalone.jar`).

### Exécution rapide (via `./test.sh`)

```bash
./test.sh
```

### Exécution manuelle (commandes Linux reproductibles)

```bash
# 1. Préparer les répertoires
rm -rf build/classes build/test-classes
mkdir -p build/classes build/test-classes

# 2. Compiler les sources principales puis les classes de test avec le JAR JUnit dans le classpath
javac -encoding UTF-8 -d build/classes src/main/java/devopsquiz/*.java
javac -encoding UTF-8 -cp "build/classes:lib/junit-platform-console-standalone.jar" \
  -d build/test-classes src/test/java/devopsquiz/*.java

# 3. Exécuter la suite complète JUnit 5
java -jar lib/junit-platform-console-standalone.jar execute \
  --class-path build/classes:build/test-classes \
  --scan-class-path \
  --fail-if-no-tests
```

### Couverture de la suite de 13 tests

| Classe de test | Auteur | Tests vérifiés |
| :--- | :---: | :--- |
| `QuestionTest` | M1 (Sarah) | **3 tests** — Bonne réponse (majuscule/minuscule/espaces), rejet d'une mauvaise réponse, rejet des saisies invalides (`"E"`, `"12"`, `""`, `null`, choix menu/thème non numériques). |
| `QuizServiceTest` | M2 (Walid) | **9 tests** — Score et pourcentage, filtrage insensible à la casse, tirage de 10 questions distinctes dans chacun des cinq thèmes et en mode Général à partir de la vraie banque, unicité des énoncés dans la banque. |
| `ScoreManagerTest` | M2 (Walid) | **1 test** — Persistance réelle des scores sur disque (`@TempDir`), relecture depuis une nouvelle instance et tri du classement (`getTopScores`). |

> **Porte qualité CI :** si un seul test échoue, JUnit retourne le code de sortie `1`. Jenkins marque immédiatement le build en **`FAILURE`** et **bloque le déploiement Docker**.

---

## 🚀 Pipeline CI/CD Jenkins

![Architecture de la chaîne CI/CD — 8 étapes DevOps](docs/assets/pipeline-cicd.svg)

Le fichier [`Jenkinsfile`](Jenkinsfile) à la racine du dépôt définit le pipeline déclaratif exécuté automatiquement à chaque modification sur GitHub :

- **Déclenchement automatique :** `pollSCM('H/2 * * * *')` interroge GitHub toutes les 2 minutes (adapté à un serveur Jenkins local sur Ubuntu/WSL non exposé publiquement).
- **Stage `Checkout` :** récupération automatique du dépôt Git configuré dans le job Jenkins.
- **Stage `Build & Check` :** exécution de `./build.sh` (`javac`, `--version`, `--check`).
- **Stage `Test`** — Exécution de `./test.sh` (compilation et passage des 13 tests JUnit 5).
- **Stage `Deploy`** — Après les tests, Jenkins construit l'image depuis le `Dockerfile` avec le tag `devopsquiz:<SHA-du-commit>`. Il crée ou réutilise le volume `devopsquiz-scores`, le monte sur `/app/data` et exécute `--check` dans un conteneur temporaire. Après succès, il applique `devopsquiz:latest` à l'image validée sur le moteur Docker de l'agent.

Un échec de compilation ou de test bloque le stage `Deploy`. Un échec de construction ou du contrôle dans Docker bloque la mise à jour de `latest`. Dans ces cas, le pipeline passe en `FAILURE`, le tag précédent reste disponible et le volume des scores est conservé.

### Configurer et lancer le pipeline dans Jenkins

L'agent Jenkins doit disposer de Git, du JDK 21 et d'un accès au moteur Docker pour exécuter `docker build` et `docker run`.

1. Dans Jenkins (`http://localhost:8080`), créez un nouvel item de type **Pipeline** (ex. `DevOpsQuiz`).
2. Dans **Pipeline → Definition**, sélectionnez **Pipeline script from SCM**.
3. Choisissez **SCM : Git**, renseignez l'URL `https://github.com/PRIXOOO/DevOpsQuiz.git` et la branche `*/develop` (ou `*/main`).
4. Conservez le **Script Path** sur `Jenkinsfile` et enregistrez.
5. Lancez un premier build manuel (**Lancer un build**) afin d'activer la planification `pollSCM('H/2 * * * *')`. Un push sur la branche surveillée déclenchera la chaîne CI/CD au prochain sondage.

---

## 🐳 Conteneurisation et exploitation Docker

![Docker — Image vs Conteneur et persistance des scores par volume](docs/assets/docker-volume.svg)

### Construction et exécution (`DEPLOY`)

Le contrôle du pipeline s'exécute sans terminal ni entrée clavier. Pour jouer, lancez le conteneur avec `-it` pour ouvrir l'entrée standard et allouer un terminal.

```bash
# Reproduire le stage Deploy depuis le checkout Git
commit="$(git rev-parse HEAD)" &&
  candidate="devopsquiz:$commit" &&
  docker build --tag "$candidate" . &&
  docker volume create devopsquiz-scores &&
  docker run --rm --volume devopsquiz-scores:/app/data "$candidate" --check &&
  docker tag "$candidate" devopsquiz:latest
```

```bash
# Jouer dans l'image validée et conserver les scores
docker run -it --rm \
  -v devopsquiz-scores:/app/data \
  --name devopsquiz-app \
  devopsquiz:latest
```

### Cycle de vie des conteneurs et preuve de persistance (`OPERATE`)

```bash
# Démarrer un conteneur persistant en arrière-plan (avec TTY ouvert)
docker run -dit --name devopsquiz-ops -v devopsquiz-scores:/app/data devopsquiz:latest

# Vérifier l'état du conteneur (Up)
docker ps -a --filter "name=devopsquiz-ops"

# Arrêter puis redémarrer le même conteneur (même CONTAINER ID)
docker stop devopsquiz-ops
docker ps -a --filter "name=devopsquiz-ops"    # Statut : Exited
docker start devopsquiz-ops
docker ps -a --filter "name=devopsquiz-ops"    # Statut : Up

# Supprimer puis recréer le conteneur : l'ID change, mais les scores du volume sont conservés !
docker rm -f devopsquiz-ops
docker run -it --rm -v devopsquiz-scores:/app/data devopsquiz:latest
# → Dans le menu, choisir « 3. Afficher les meilleurs scores » pour vérifier la persistance
```

### Différence entre Image Docker et Conteneur Docker

| Critère | Image Docker (`devopsquiz:latest`) | Conteneur Docker (`devopsquiz-ops`) |
| :--- | :--- | :--- |
| **Nature** | Modèle immuable en **lecture seule**, généré à partir du `Dockerfile`. | **Instance active** (processus isolé) créée à partir d'une image via `docker run`. |
| **Contenu** | OS minimal + JDK Temurin 21 + code compilé (`build/classes`) + scripts + `ENTRYPOINT`. | Couche inscriptible temporaire + processus JVM `DevOpsQuizApp` en cours d'exécution. |
| **Durée de vie** | Persistante tant qu'elle n'est pas supprimée (`docker rmi`). | Éphémère : ses fichiers locaux disparaissent au `docker rm`, sauf ceux stockés dans un **volume Docker** (`/app/data`). |

---

## 📊 Supervision et analyse d'incident (`MONITOR`)

L'application embarque la classe `AppLogger`, qui horodate chaque événement dans la console (capturée par Docker) et dans le fichier `logs/devopsquiz.log` :

```bash
# Consulter les logs d'un conteneur Docker
docker logs devopsquiz-ops

# Suivre les logs en temps réel
docker logs -f devopsquiz-ops

# Consulter le journal applicatif en local
cat logs/devopsquiz.log
```

### Exemple d'incident simulé et résolu

| Étape | Commit | Observation dans `docker logs` | Analyse & résolution |
| :--- | :---: | :--- | :--- |
| **1. Incident simulé** | `fd43989` | `[ERROR] Échec critique au démarrage : Fichier de configuration introuvable (config/quiz.properties).` | Le conteneur quitte immédiatement avec le code `1` car `config/quiz.properties` n'est pas embarqué dans l'image. |
| **2. Correctif** | `fb08517` | `[WARN] Fichier config/quiz.properties absent — chargement de la configuration par défaut.` | `verifyRuntimeConfiguration()` bascule proprement sur les paramètres par défaut ; le menu s'ouvre et quitte avec le code `0`. |
| **3. Validation** | `01112d4` | `[INFO] Début de partie — Thème : General (10 questions).` <br/> `[INFO] Fin de partie — Thème : General \| Score : 2/10` | Le cycle complet d'une partie jouée dans le conteneur est tracé de bout en bout. |

---

## 🌿 Workflow Git et gestion des versions

Le dépôt applique un flux Git structuré avec revues croisées par *Pull Requests* :

```mermaid
gitGraph
    commit id: "init"
    branch develop
    checkout develop
    branch feature/questions
    commit id: "F1: 20 QCM"
    checkout develop
    merge feature/questions id: "PR #18"
    branch feature/menu-validation
    commit id: "F5: Menu & --check"
    checkout develop
    merge feature/menu-validation id: "PR #19"
    commit id: "F2-F4: Quiz & Scores"
    branch chore/jenkins-build
    commit id: "build.sh & Jenkinsfile"
    checkout develop
    merge chore/jenkins-build id: "PR #20"
    branch test/junit-suite
    commit id: "6 tests JUnit 5"
    checkout develop
    merge test/junit-suite id: "PR #21"
    checkout main
    merge develop tag: "v1.0.0"
    checkout develop
    branch feature/shuffle-questions
    commit id: "Mélange aléatoire"
    checkout develop
    merge feature/shuffle-questions
    checkout main
    merge develop tag: "v1.1.0"
    commit id: "Dockerfile"
    checkout develop
    commit id: "AppLogger & correctif"
    commit id: "README & visuels"
```

- **`main`** : branche des livrables stables (`v1.0.0`, `v1.1.0`).
- **`develop`** : branche d'intégration continue des fonctionnalités validées.
- **Historique complet des versions :** consulter [`CHANGELOG.md`](CHANGELOG.md).

---

## 👥 Équipe et répartition

Projet réalisé en binôme en **L3 MIAGE APP** :

| Membre | Compte GitHub | Responsabilités principales |
| :--- | :---: | :--- |
| **Sarah Yahou (M1)** | [@sarahyahou](https://github.com/sarahyahou) | Initialisation Git, modèle `Question` & banque de 20 QCM (F1), menu console & validation des saisies (F5), 3 tests `QuestionTest`, déclencheur Jenkins, releases (`v1.0.0`, `v1.1.0`, `CHANGELOG.md`), journalisation `AppLogger` & analyse d'incident (`MONITOR`). |
| **Walid Kebbache (M2)** | [@PRIXOOO](https://github.com/PRIXOOO) | Environnement WSL/Ubuntu, moteur `QuizService` (F2, F3), persistance `ScoreManager` (F4), scripts `build.sh` / `test.sh`, 3 tests (`QuizServiceTest`, `ScoreManagerTest`), `Dockerfile`, volume Docker (`DEPLOY`) et cycle de vie des conteneurs (`OPERATE`). |

---

<div align="center">
  <sub>Mini-projet DevOps — L3 MIAGE APP • Compilé sans Maven avec <code>javac</code>, testé avec JUnit 5, orchestré par Jenkins et déployé sous Docker.</sub>
</div>
<!-- Demo declenchement CI/CD -->
<!-- Demo declenchement CI/CD -->
<!-- Demo declenchement CI/CD -->
