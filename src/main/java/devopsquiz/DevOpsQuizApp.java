package devopsquiz;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DevOpsQuizApp {

    public static final String APP_VERSION = "1.1.0";

    public static void main(String[] args) {
        AppLogger.info("Démarrage de DevOpsQuiz v" + APP_VERSION);

        if (args != null && args.length > 0) {
            String option = args[0].trim();
            if ("--check".equalsIgnoreCase(option)) {
                int exitCode = runHealthCheck();
                if (exitCode != 0) {
                    System.exit(exitCode);
                }
                return;
            }
            if ("--version".equalsIgnoreCase(option)) {
                System.out.println("DevOpsQuiz version " + APP_VERSION);
                return;
            }
            AppLogger.error("Option CLI inconnue reçue : " + option);
            System.err.println("Usage : java devopsquiz.DevOpsQuizApp [--check | --version]");
            System.exit(1);
        }

        verifyRuntimeConfiguration();

        try (Scanner scanner = new Scanner(System.in)) {
            runInteractiveMenu(scanner);
        }
        AppLogger.info("Arrêt normal de DevOpsQuiz.");
    }

    private static void verifyRuntimeConfiguration() {
        Path configPath = Paths.get("config", "quiz.properties");
        if (!Files.exists(configPath)) {
            AppLogger.warn("Fichier " + configPath + " absent — chargement de la configuration par défaut.");
            return;
        }
        AppLogger.info("Configuration chargée depuis " + configPath);
    }

    public static int runHealthCheck() {
        AppLogger.info("Exécution du contrôle de santé (--check)...");
        List<Question> questions = QuestionBank.getAllQuestions();
        for (String category : QuestionBank.CATEGORIES) {
            long count = questions.stream().filter(q -> q.getCategory().equalsIgnoreCase(category)).count();
            if (count < QuizService.DEFAULT_QUIZ_SIZE) {
                AppLogger.error("[CHECK KO] Thème incomplet : " + category
                        + " (" + count + "/" + QuizService.DEFAULT_QUIZ_SIZE + " questions).");
                return 1;
            }
        }
        String okMessage = "[CHECK OK] DevOpsQuiz opérationnel — "
                + questions.size() + " questions chargées sur "
                + QuestionBank.CATEGORIES.size() + " thèmes.";
        AppLogger.info(okMessage);
        return 0;
    }

    public static int parseMenuChoice(String input) {
        if (input == null) {
            return -1;
        }
        String trimmed = input.trim();
        return switch (trimmed) {
            case "1" -> 1;
            case "2" -> 2;
            case "3" -> 3;
            case "4" -> 4;
            default -> -1;
        };
    }

    public static int parseThemeChoice(String input) {
        if (input == null) {
            return -1;
        }
        String trimmed = input.trim();
        return switch (trimmed) {
            case "0" -> 0;
            case "1" -> 1;
            case "2" -> 2;
            case "3" -> 3;
            case "4" -> 4;
            case "5" -> 5;
            case "6" -> 6;
            default -> -1;
        };
    }

    public static boolean isValidQuizAnswer(String input) {
        if (input == null) {
            return false;
        }
        String trimmed = input.trim().toUpperCase();
        return "A".equals(trimmed)
                || "B".equals(trimmed)
                || "C".equals(trimmed)
                || "D".equals(trimmed);
    }

    public static String normalizeQuizAnswer(String input) {
        if (!isValidQuizAnswer(input)) {
            throw new IllegalArgumentException("Réponse invalide : veuillez saisir A, B, C ou D.");
        }
        return input.trim().toUpperCase();
    }

    public static void runInteractiveMenu(Scanner scanner) {
        boolean running = true;
        while (running) {
            printMainMenu();
            if (!scanner.hasNextLine()) {
                AppLogger.warn("Fin de l'entrée standard détectée. Fermeture de DevOpsQuiz.");
                break;
            }
            String rawChoice = scanner.nextLine();
            int choice = parseMenuChoice(rawChoice);
            switch (choice) {
                case 1 -> handleStartQuiz(scanner);
                case 2 -> displayRules();
                case 3 -> displayHighScores();
                case 4 -> {
                    AppLogger.info("Fermeture demandée par l'utilisateur.");
                    System.out.println("Merci d'avoir utilisé DevOpsQuiz. À bientôt !");
                    running = false;
                }
                default -> AppLogger.warn("Choix menu invalide saisi : '" + rawChoice + "'. Veuillez entrer un chiffre entre 1 et 4.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n==========================================");
        System.out.println("          DEVOPS QUIZ — MENU PRINCIPAL    ");
        System.out.println("==========================================");
        System.out.println("  1. Commencer un quiz");
        System.out.println("  2. Consulter les règles");
        System.out.println("  3. Afficher les meilleurs scores");
        System.out.println("  4. Quitter");
        System.out.print("Votre choix (1-4) : ");
    }

    private static void handleStartQuiz(Scanner scanner) {
        while (true) {
            System.out.println("\n--- CHOIX DU THÈME ---");
            System.out.println("  1. Linux");
            System.out.println("  2. Git");
            System.out.println("  3. DevOps");
            System.out.println("  4. Jenkins");
            System.out.println("  5. Docker");
            System.out.println("  6. Général (multidisciplinaire)");
            System.out.println("  0. Retour au menu principal");
            System.out.print("Sélectionnez un thème (0-6) : ");

            if (!scanner.hasNextLine()) {
                return;
            }
            String rawTheme = scanner.nextLine();
            int themeChoice = parseThemeChoice(rawTheme);
            if (themeChoice == -1) {
                AppLogger.warn("Choix de thème invalide saisi : '" + rawTheme + "'. Veuillez entrer un chiffre entre 0 et 6.");
                continue;
            }
            if (themeChoice == 0) {
                AppLogger.info("Retour au menu principal depuis la sélection de thème.");
                return;
            }

            String selectedTheme = switch (themeChoice) {
                case 1 -> "Linux";
                case 2 -> "Git";
                case 3 -> "DevOps";
                case 4 -> "Jenkins";
                case 5 -> "Docker";
                default -> "General";
            };

            QuizService quizService = new QuizService(QuestionBank.getAllQuestions());
            List<Question> questions = "General".equals(selectedTheme)
                    ? quizService.getGeneralQuiz()
                    : quizService.getShuffledCategoryQuiz(selectedTheme);

            AppLogger.info("Début de partie — Thème : " + selectedTheme + " (" + questions.size() + " questions).");

            List<String> userAnswers = new ArrayList<>();
            for (int i = 0; i < questions.size(); i++) {
                Question q = questions.get(i);
                System.out.println("\nQuestion " + (i + 1) + "/" + questions.size() + " :");
                System.out.print(q.formatForDisplay());

                String normalizedAnswer = null;
                while (normalizedAnswer == null) {
                    System.out.print("Votre réponse (A, B, C ou D) : ");
                    if (!scanner.hasNextLine()) {
                        AppLogger.warn("Interruption de partie : fin de l'entrée standard.");
                        return;
                    }
                    String rawAnswer = scanner.nextLine();
                    if (!isValidQuizAnswer(rawAnswer)) {
                        AppLogger.warn("Réponse invalide saisie : '" + rawAnswer + "'. Veuillez saisir A, B, C ou D.");
                        continue;
                    }
                    normalizedAnswer = normalizeQuizAnswer(rawAnswer);
                }

                userAnswers.add(normalizedAnswer);
                if (quizService.checkAnswer(q, normalizedAnswer)) {
                    System.out.println("-> Bonne réponse !");
                } else {
                    System.out.println("-> Mauvaise réponse. La bonne réponse était : " + q.getCorrectAnswer());
                }
            }

            int score = quizService.calculateScore(questions, userAnswers);
            System.out.println("\n==========================================");
            System.out.println("               RÉSULTAT DU QUIZ           ");
            System.out.println("==========================================");
            System.out.println(quizService.buildSummary(score, questions.size()));

            AppLogger.info("Fin de partie — Thème : " + selectedTheme + " | Score : " + score + "/" + questions.size());

            System.out.print("Entrez votre pseudo pour enregistrer votre score (Entrée pour 'Joueur') : ");
            if (scanner.hasNextLine()) {
                String pseudo = scanner.nextLine().trim().replace(";", "_");
                if (pseudo.isEmpty()) {
                    pseudo = "Joueur";
                }
                try {
                    new ScoreManager().saveScore(pseudo, score);
                    AppLogger.info("Score enregistré pour " + pseudo + " (" + score + " pts).");
                } catch (IOException e) {
                    AppLogger.error("Impossible d'enregistrer le score : " + e.getMessage());
                }
            }
            return;
        }
    }

    public static void displayRules() {
        AppLogger.info("Consultation des règles du quiz.");
        System.out.println("\n==========================================");
        System.out.println("           RÈGLES DU DEVOPS QUIZ          ");
        System.out.println("==========================================");
        System.out.println("- 5 thèmes disponibles : Linux, Git, DevOps, Jenkins et Docker.");
        System.out.println("- Choisissez un thème précis ou le mode Général.");
        System.out.println("- Chaque partie comporte " + QuizService.DEFAULT_QUIZ_SIZE + " questions.");
        System.out.println("- Chaque question propose 4 choix : A, B, C ou D.");
        System.out.println("- Chaque bonne réponse rapporte 1 point.");
        System.out.println("- En fin de partie, vous obtenez votre note, votre pourcentage et un message.");
        System.out.println("- Le classement est accessible depuis le menu principal.");
    }

    private static void displayHighScores() {
        AppLogger.info("Consultation des meilleurs scores.");
        System.out.println();
        try {
            System.out.println(new ScoreManager().formatTopScores(5));
        } catch (IOException e) {
            AppLogger.error("Impossible de lire les meilleurs scores : " + e.getMessage());
        }
    }
}
