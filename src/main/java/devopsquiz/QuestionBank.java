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

        // --- THÈME 1 : LINUX ---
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

        questions.add(new Question(
            "Linux",
            "Quelle commande recherche récursivement les fichiers nommés « settings.conf » à partir du répertoire courant ?",
            new String[]{
                "grep -r settings.conf .",
                "ls -a settings.conf",
                "find . -type f -name settings.conf",
                "stat settings.conf"
            },
            'C'
        ));

        questions.add(new Question(
            "Linux",
            "Quelle commande affiche l'utilisation et l'espace disponible des systèmes de fichiers montés dans un format lisible ?",
            new String[]{
                "df -h",
                "du -sh .",
                "free -h",
                "lsblk -f"
            },
            'A'
        ));

        questions.add(new Question(
            "Linux",
            "Quelle commande affiche les 50 dernières lignes de « app.log », puis suit les nouvelles lignes ?",
            new String[]{
                "head -n 50 app.log",
                "tail -n 50 app.log",
                "grep -n 50 app.log",
                "tail -n 50 -f app.log"
            },
            'D'
        ));

        questions.add(new Question(
            "Linux",
            "Quelle redirection ajoute la sortie standard d'une commande à la fin de « sortie.log » ?",
            new String[]{
                "2>> sortie.log",
                ">> sortie.log",
                "> sortie.log",
                "< sortie.log"
            },
            'B'
        ));

        questions.add(new Question(
            "Linux",
            "Quelle commande affiche uniquement les messages du journal systemd associés à l'unité nginx.service ?",
            new String[]{
                "systemctl is-active nginx.service",
                "journalctl -k",
                "journalctl -u nginx.service",
                "dmesg -l err"
            },
            'C'
        ));

        questions.add(new Question(
            "Linux",
            "Quel signal la commande « kill 1234 » envoie-t-elle par défaut au processus 1234 ?",
            new String[]{
                "SIGTERM",
                "SIGKILL",
                "SIGSTOP",
                "SIGHUP"
            },
            'A'
        ));

        // --- THÈME 2 : GIT ---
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

        questions.add(new Question(
            "Git",
            "Quelle commande récupère les nouveaux objets et les références distantes d'origin sans intégrer les changements dans la branche courante ?",
            new String[]{
                "git pull origin",
                "git fetch origin",
                "git push origin",
                "git merge origin/main"
            },
            'B'
        ));

        questions.add(new Question(
            "Git",
            "Quelle commande crée la branche locale « correctif » depuis le commit courant et s'y place immédiatement ?",
            new String[]{
                "git branch correctif",
                "git switch correctif",
                "git branch -m correctif",
                "git switch -c correctif"
            },
            'D'
        ));

        questions.add(new Question(
            "Git",
            "Quelle commande affiche les modifications déjà indexées par rapport au dernier commit ?",
            new String[]{
                "git diff",
                "git log --oneline",
                "git diff --staged",
                "git show HEAD"
            },
            'C'
        ));

        questions.add(new Question(
            "Git",
            "Dans GitHub, quel objet permet de proposer la fusion d'une branche dans une autre et de demander une revue du code ?",
            new String[]{
                "Une pull request",
                "Une issue",
                "Une release",
                "Un fork"
            },
            'A'
        ));

        questions.add(new Question(
            "Git",
            "Un fichier « config.local » est déjà suivi par Git. Quelle action le retire de l'index tout en conservant la copie locale ?",
            new String[]{
                "Ajouter config.local à .gitignore",
                "Exécuter git restore config.local",
                "Exécuter git rm config.local",
                "Exécuter git rm --cached config.local"
            },
            'D'
        ));

        questions.add(new Question(
            "Git",
            "Quelle commande Git affiche l'identifiant du commit actuellement extrait dans le répertoire de travail ?",
            new String[]{
                "git remote -v",
                "git rev-parse HEAD",
                "git branch --show-current",
                "git diff --name-only"
            },
            'B'
        ));

        // --- THÈME 3 : DEVOPS ---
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

        questions.add(new Question(
            "DevOps",
            "Quel objectif caractérise l'intégration continue (CI) ?",
            new String[]{
                "Installer chaque version automatiquement en production",
                "Intégrer les petits changements fréquemment avec une compilation et des tests automatisés",
                "Exécuter les tests uniquement après chaque mise en production",
                "Regrouper les intégrations à la fin de chaque version"
            },
            'B'
        ));

        questions.add(new Question(
            "DevOps",
            "Quel exemple relève de l'infrastructure en tant que code (IaC) ?",
            new String[]{
                "Décrire un serveur dans un ticket et le configurer via une console",
                "Archiver une capture d'écran des réglages d'un serveur",
                "Décrire réseaux et machines dans des fichiers versionnés appliqués par un outil",
                "Surveiller l'utilisation de la mémoire dans un tableau de bord"
            },
            'C'
        ));

        questions.add(new Question(
            "DevOps",
            "Comment procède un déploiement canari ?",
            new String[]{
                "Remplacer toutes les instances en même temps",
                "Tester la version sur le poste du développeur avant toute mise en ligne",
                "Basculer tout le trafic d'un environnement bleu vers un environnement vert",
                "Exposer d'abord la nouvelle version à une faible part du trafic, puis élargir si les indicateurs sont bons"
            },
            'D'
        ));

        questions.add(new Question(
            "DevOps",
            "À quoi sert un retour arrière (rollback) après un déploiement défaillant ?",
            new String[]{
                "Rétablir une version déployée connue comme fonctionnelle",
                "Relancer la même version défaillante sans changer la cible",
                "Supprimer les journaux liés à la version défaillante",
                "Créer une nouvelle branche depuis le dernier commit"
            },
            'A'
        ));

        questions.add(new Question(
            "DevOps",
            "Quelle donnée permet de suivre le 95e percentile du temps de réponse HTTP sur un tableau de bord ?",
            new String[]{
                "Un journal contenant uniquement les exceptions Java",
                "Une trace d'une requête choisie au hasard",
                "Un histogramme des durées des requêtes HTTP",
                "Un compteur du nombre total de requêtes"
            },
            'C'
        ));

        questions.add(new Question(
            "DevOps",
            "Comment transmettre un jeton de déploiement à un pipeline sans l'enregistrer dans le dépôt ?",
            new String[]{
                "L'inscrire dans le script de build",
                "Le stocker dans un gestionnaire de secrets et l'injecter à l'exécution",
                "L'ajouter à la description du commit",
                "L'intégrer à l'image distribuée à chaque équipe"
            },
            'B'
        ));

        // --- THÈME 4 : JENKINS ---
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

        questions.add(new Question(
            "Jenkins",
            "Dans un pipeline déclaratif Jenkins, quel bloc indique où le pipeline ou un stage s'exécute ?",
            new String[]{
                "steps",
                "triggers",
                "post",
                "agent"
            },
            'D'
        ));

        questions.add(new Question(
            "Jenkins",
            "Quel bloc placé dans « post » exécute ses étapes quelle que soit l'issue du pipeline ?",
            new String[]{
                "always",
                "success",
                "failure",
                "unstable"
            },
            'A'
        ));

        questions.add(new Question(
            "Jenkins",
            "Quelle étape conserve un fichier produit par le build pour qu'il reste téléchargeable depuis Jenkins ?",
            new String[]{
                "checkout scm",
                "stash",
                "archiveArtifacts",
                "junit"
            },
            'C'
        ));

        questions.add(new Question(
            "Jenkins",
            "Où stocker un jeton d'accès pour le référencer par son identifiant dans un pipeline Jenkins ?",
            new String[]{
                "Dans la description du job",
                "Dans le magasin d'identifiants Jenkins (Credentials)",
                "Dans le Jenkinsfile versionné",
                "Dans un rapport JUnit"
            },
            'B'
        ));

        questions.add(new Question(
            "Jenkins",
            "Quelle option déclarative désactive le checkout réalisé par défaut sur l'agent ?",
            new String[]{
                "disableConcurrentBuilds()",
                "skipStagesAfterUnstable()",
                "timestamps()",
                "skipDefaultCheckout()"
            },
            'D'
        ));

        questions.add(new Question(
            "Jenkins",
            "Quelle étape Jenkins exécute une commande du shell sur un agent Ubuntu ?",
            new String[]{
                "sh",
                "bat",
                "input",
                "echo"
            },
            'A'
        ));

        // --- THÈME 5 : DOCKER ---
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

        questions.add(new Question(
            "Docker",
            "Quelle commande liste aussi les conteneurs arrêtés ?",
            new String[]{
                "docker ps",
                "docker image ls",
                "docker ps -a",
                "docker volume ls"
            },
            'C'
        ));

        questions.add(new Question(
            "Docker",
            "Quel fichier permet d'exclure des fichiers du contexte envoyé à « docker build » ?",
            new String[]{
                ".dockerignore",
                ".gitignore",
                "Dockerfile",
                "compose.yaml"
            },
            'A'
        ));

        questions.add(new Question(
            "Docker",
            "Quelle instruction place les commandes Dockerfile suivantes dans le répertoire « /app » ?",
            new String[]{
                "RUN cd /app",
                "VOLUME /app",
                "COPY . /app",
                "WORKDIR /app"
            },
            'D'
        ));

        questions.add(new Question(
            "Docker",
            "Quel effet a l'option « --rm » de « docker run » sur le conteneur lancé ?",
            new String[]{
                "Elle efface l'image à l'arrêt",
                "Elle supprime automatiquement le conteneur quand il se termine",
                "Elle efface les volumes nommés montés par le conteneur",
                "Elle arrête le conteneur quand le terminal perd sa connexion"
            },
            'B'
        ));

        questions.add(new Question(
            "Docker",
            "Quelle commande ajoute l'étiquette « devopsquiz:latest » à une image locale « devopsquiz:candidate » déjà construite ?",
            new String[]{
                "docker tag devopsquiz:candidate devopsquiz:latest",
                "docker pull devopsquiz:latest",
                "docker push devopsquiz:candidate",
                "docker rename devopsquiz:candidate devopsquiz:latest"
            },
            'A'
        ));

        questions.add(new Question(
            "Docker",
            "Quelle combinaison d'options garde l'entrée standard ouverte et alloue un terminal pour jouer depuis la console ?",
            new String[]{
                "docker run -d",
                "docker run --rm",
                "docker run -it",
                "docker run -t"
            },
            'C'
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
