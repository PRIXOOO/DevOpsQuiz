package devopsquiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {

    public static final List<String> CATEGORIES = List.of(
        "Linux", "Git", "DevOps", "Jenkins", "Docker"
    );

    public static List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();

        // --- THÈME 1 : LINUX (4 questions) ---
        questions.add(new Question(
            "Linux",
            "Qu'ont en commun toutes les distributions Linux (Ubuntu, Debian, Fedora, RHEL) ?",
            new String[]{
                "L'interface graphique par défaut",
                "Le noyau Linux",
                "Le gestionnaire de paquets",
                "La structure du répertoire /home"
            },
            'B'
        ));

        questions.add(new Question(
            "Linux",
            "Quelle commande affiche le chemin du répertoire courant dans le terminal ?",
            new String[]{
                "ls",
                "cd",
                "pwd",
                "whoami"
            },
            'C'
        ));

        questions.add(new Question(
            "Linux",
            "Après la commande « chmod 750 deploy.sh », quels sont les droits du groupe ?",
            new String[]{
                "Lecture et exécution (r-x)",
                "Aucun droit (---)",
                "Lecture seule (r--)",
                "Lecture, écriture et exécution (rwx)"
            },
            'A'
        ));

        questions.add(new Question(
            "Linux",
            "Quelle commande démarre le service nginx immédiatement ET l'active au démarrage du système ?",
            new String[]{
                "systemctl start nginx",
                "systemctl status nginx",
                "systemctl restart nginx",
                "systemctl enable --now nginx"
            },
            'D'
        ));

        // --- THÈME 2 : GIT (4 questions) ---
        questions.add(new Question(
            "Git",
            "Quelle commande place un fichier modifié dans l'index (staging area) avant un commit ?",
            new String[]{
                "git commit",
                "git add",
                "git push",
                "git init"
            },
            'B'
        ));

        questions.add(new Question(
            "Git",
            "Quel élément faut-il copier dans GitHub (Settings > SSH and GPG keys) pour s'authentifier en SSH ?",
            new String[]{
                "La clé privée id_ed25519",
                "Le contenu de la clé publique id_ed25519.pub",
                "Le mot de passe de session Ubuntu",
                "Le fichier .gitignore"
            },
            'B'
        ));

        questions.add(new Question(
            "Git",
            "Selon le versionnement sémantique (SemVer), l'application est en 1.4.2 et on corrige un bug sans ajouter de fonctionnalité. Quelle est la nouvelle version ?",
            new String[]{
                "1.4.3",
                "1.5.0",
                "2.0.0",
                "1.5.2"
            },
            'A'
        ));

        questions.add(new Question(
            "Git",
            "Un commit erroné a déjà été poussé sur GitHub (branche partagée). Quelle commande permet de l'annuler proprement sans réécrire l'historique ?",
            new String[]{
                "git reset --hard <hash>",
                "git push --force",
                "git revert <hash>",
                "git clean -fd"
            },
            'C'
        ));

        // --- THÈME 3 : DEVOPS (4 questions) ---
        questions.add(new Question(
            "DevOps",
            "Que signifie l'acronyme CALMS qui résume les 5 piliers du DevOps ?",
            new String[]{
                "Culture, Automation, Lean, Measurement, Sharing",
                "Code, Automation, Linux, Monitoring, Speed",
                "Culture, Agile, Lean, Measurement, Scrum",
                "Continuous, Automation, Loop, Monitoring, Sharing"
            },
            'A'
        ));

        questions.add(new Question(
            "DevOps",
            "Quelle définition décrit le mieux le DevOps ?",
            new String[]{
                "Un outil unique servant à automatiser les déploiements",
                "Un langage déclaratif pour décrire les serveurs",
                "Une culture, des pratiques et des outils favorisant la collaboration continue entre Dev et Ops",
                "Une méthode séquentielle inspirée du cycle en V"
            },
            'C'
        ));

        questions.add(new Question(
            "DevOps",
            "Quelle est la différence entre Continuous Delivery et Continuous Deployment ?",
            new String[]{
                "Continuous Delivery ne lance pas les tests unitaires",
                "Continuous Delivery garde le logiciel prêt à livrer (mise en prod manuelle), alors que Continuous Deployment déploie automatiquement en production",
                "Continuous Deployment s'utilise uniquement sans Git",
                "Il n'y a aucune différence entre les deux termes"
            },
            'B'
        ));

        questions.add(new Question(
            "DevOps",
            "Dans quel modèle de service Cloud le fournisseur gère-t-il l'infrastructure et le runtime, tandis que vous gérez uniquement votre code et vos données ?",
            new String[]{
                "IaaS (Infrastructure as a Service)",
                "PaaS (Platform as a Service)",
                "SaaS (Software as a Service)",
                "On-Premise"
            },
            'B'
        ));

        // --- THÈME 4 : JENKINS (4 questions) ---
        questions.add(new Question(
            "Jenkins",
            "Où place-t-on le fichier Jenkinsfile dans une approche Pipeline as Code ?",
            new String[]{
                "Dans le dossier /var/lib/jenkins sur le serveur",
                "À la racine du dépôt Git du projet",
                "Dans le dossier build/classes",
                "Dans le fichier .gitignore"
            },
            'B'
        ));

        questions.add(new Question(
            "Jenkins",
            "Quelle version de Java est requise pour exécuter la version LTS récente de Jenkins ?",
            new String[]{
                "Java 8",
                "Java 11",
                "Java 17",
                "Java 21 ou 25"
            },
            'D'
        ));

        questions.add(new Question(
            "Jenkins",
            "Dans un pipeline Jenkins, un test unitaire échoue et le script de test renvoie le code de sortie 1. Quel est le statut final du build ?",
            new String[]{
                "SUCCESS (vert)",
                "UNSTABLE (jaune)",
                "FAILURE (rouge)",
                "ABORTED (gris)"
            },
            'C'
        ));

        questions.add(new Question(
            "Jenkins",
            "Jenkins tourne en local sur votre PC (localhost) et n'est pas joignable depuis Internet. Quel déclencheur permet de lancer un build après un push GitHub ?",
            new String[]{
                "githubPush() via un webhook direct",
                "pollSCM('H/5 * * * *')",
                "dockerPush()",
                "Aucun déclencheur automatique n'est possible"
            },
            'B'
        ));

        // --- THÈME 5 : DOCKER (4 questions) ---
        questions.add(new Question(
            "Docker",
            "Quelle phrase décrit le mieux la différence entre une image Docker et un conteneur ?",
            new String[]{
                "Ce sont deux synonymes pour désigner une machine virtuelle",
                "L'image est un modèle en lecture seule ; le conteneur en est une instance en cours d'exécution",
                "Le conteneur est un fichier texte et l'image est un processus",
                "L'image s'exécute sur l'hôte et le conteneur dans un hyperviseur"
            },
            'B'
        ));

        questions.add(new Question(
            "Docker",
            "Que signifie l'option « -p 8081:8080 » dans une commande docker run ?",
            new String[]{
                "Le conteneur est limité à 8081 Mo de RAM",
                "Le port 8080 de la machine hôte est redirigé vers le port 8081 du conteneur",
                "Le port 8081 de la machine hôte est redirigé vers le port 8080 du conteneur",
                "Le conteneur démarre 8081 processus en parallèle"
            },
            'C'
        ));

        questions.add(new Question(
            "Docker",
            "On supprime un conteneur avec « docker rm ». Que deviennent les fichiers qu'il a écrits pendant son exécution ?",
            new String[]{
                "Ils sont automatiquement copiés dans l'image d'origine",
                "Ils sont perdus, sauf ceux écrits dans un volume Docker",
                "Ils sont envoyés sur Docker Hub",
                "Ils sont sauvegardés dans le fichier Dockerfile"
            },
            'B'
        ));

        questions.add(new Question(
            "Docker",
            "Quel est le principal avantage d'un build Docker multi-étapes (FROM ... AS build) pour une application Java ?",
            new String[]{
                "Obtenir une image finale légère contenant uniquement le JRE et le .jar, sans le JDK ni les fichiers sources",
                "Remplacer complètement le Jenkinsfile",
                "Exécuter plusieurs bases de données dans un même conteneur",
                "Éviter d'écrire un fichier .dockerignore"
            },
            'A'
        ));

        return Collections.unmodifiableList(questions);
    }

    public static List<Question> getQuestionsByCategory(String category) {
        if (category == null || category.isBlank()
                || category.equalsIgnoreCase("General")
                || category.equalsIgnoreCase("Général")) {
            return getAllQuestions();
        }
        List<Question> filtered = new ArrayList<>();
        for (Question q : getAllQuestions()) {
            if (q.getCategory().equalsIgnoreCase(category.trim())) {
                filtered.add(q);
            }
        }
        return Collections.unmodifiableList(filtered);
    }

    public static int count() {
        return getAllQuestions().size();
    }
}
