# Changelog

Toutes les évolutions notables de **DevOpsQuiz** sont consignées dans ce fichier.

## [1.2.0] - 2026-12-12

### Ajouté
- Extension de la banque à 50 QCM répartis sur 5 thèmes (Linux, Git, DevOps, Jenkins, Docker).
- Ajout des logs horodatés (`AppLogger`) et extension à 13 tests unitaires JUnit 5.
- Conteneurisation avec `Dockerfile` et persistance des scores via un volume Docker.

## [1.1.0] - 2026-12-03

### Ajouté
- Mélange aléatoire des questions lors de la génération d'un quiz (`Collections.shuffle` dans `QuizService.getGeneralQuiz` et `getShuffledCategoryQuiz`).
- Mise à jour de la version de l'application vers `1.1.0` (`--version`).

## [1.0.0] - 2026-12-03

### Ajouté
- Modèle `Question` et banque de 20 QCM répartis sur 5 catégories (`QuestionBank`).
- Application console interactive `DevOpsQuizApp` avec contrôle de santé (`--check`) et affichage de version (`--version`).
- Logique de sélection, calcul de score et bilan (`QuizService`), ainsi que persistance/classement des scores (`ScoreManager`).
- Suite de 6 tests unitaires JUnit 5 Standalone exécutés via `./test.sh`.
- Pipeline Jenkins (`Jenkinsfile`) et scripts de build/test (`build.sh`, `test.sh`) sans Maven.
