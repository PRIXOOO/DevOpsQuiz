# DevOpsQuiz

Application Java en mode console avec pipeline CI/CD (`javac`, JUnit 5 sans Maven, Jenkins et Docker).

## Compilation et exécution locale

```bash
./build.sh
java -cp build/classes devopsquiz.DevOpsQuizApp
```

## Tests unitaires (JUnit 5)

```bash
./test.sh
```

## Conteneurisation Docker

```bash
# Construire l'image Docker
docker build -t devopsquiz:1.1.0 -t devopsquiz:latest .

# Vérifier la version et l'état de l'application
docker run --rm devopsquiz:latest --version
docker run --rm devopsquiz:latest --check

# Lancer l'application en mode interactif
docker run -it --rm devopsquiz:latest
```
