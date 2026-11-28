package devopsquiz;

import java.util.List;
import java.util.Scanner;

public class DevOpsQuizApp {

    public static final String APP_VERSION = "1.0.0-dev";

    public static void main(String[] args) {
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
            System.err.println("Option inconnue : " + option);
            System.err.println("Usage : java devopsquiz.DevOpsQuizApp [--check | --version]");
            System.exit(1);
        }

        try (Scanner scanner = new Scanner(System.in)) {
            runInteractiveMenu(scanner);
        }
    }

    public static int runHealthCheck() {
        List<Question> questions = QuestionBank.getAllQuestions();
        if (questions == null || questions.size() < 20) {
            System.err.println("[CHECK KO] Banque de questions incomplète (minimum 20 requis).");
            return 1;
        }
        for (String category : QuestionBank.CATEGORIES) {
            List<Question> byCategory = QuestionBank.getQuestionsByCategory(category);
            if (byCategory.size() < 4) {
                System.err.println("[CHECK KO] Thème incomplet : " + category);
                return 1;
            }
        }
        System.out.println("[CHECK OK] DevOpsQuiz opérationnel — "
                + questions.size() + " questions chargées sur "
                + QuestionBank.CATEGORIES.size() + " thèmes.");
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
                System.out.println("\nFin de l'entrée standard. Fermeture de DevOpsQuiz.");
                break;
            }
            int choice = parseMenuChoice(scanner.nextLine());
            switch (choice) {
                case 1 -> handleStartQuiz(scanner);
                case 2 -> displayRules();
                case 3 -> displayHighScores();
                case 4 -> {
                    System.out.println("Merci d'avoir utilisé DevOpsQuiz. À bientôt !");
                    running = false;
                }
                default -> System.out.println("[Erreur de saisie] Choix invalide. Veuillez entrer un chiffre entre 1 et 4.");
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
            int themeChoice = parseThemeChoice(scanner.nextLine());
            if (themeChoice == -1) {
                System.out.println("[Erreur de saisie] Choix invalide. Veuillez entrer un chiffre entre 0 et 6.");
                continue;
            }
            if (themeChoice == 0) {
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
            int available = QuestionBank.getQuestionsByCategory(selectedTheme).size();
            System.out.println("\n[Info] Thème sélectionné : " + selectedTheme
                    + " (" + available + " questions prêtes dans QuestionBank).");
            System.out.println("[Info] Le déroulement de la partie sera connecté dès l'intégration de QuizService (tâche #6).");
            return;
        }
    }

    public static void displayRules() {
        System.out.println("\n==========================================");
        System.out.println("           RÈGLES DU DEVOPS QUIZ          ");
        System.out.println("==========================================");
        System.out.println("- 5 thèmes disponibles : Linux, Git, DevOps, Jenkins et Docker.");
        System.out.println("- Choisissez un thème précis ou le mode Général.");
        System.out.println("- Chaque question propose 4 choix : A, B, C ou D.");
        System.out.println("- Chaque bonne réponse rapporte 1 point.");
        System.out.println("- Votre score final, votre pourcentage et votre classement sont affichés en fin de partie.");
    }

    private static void displayHighScores() {
        System.out.println("\n--- MEILLEURS SCORES ---");
        System.out.println("[Info] L'historique des scores sera affiché dès l'intégration de ScoreManager (tâche #8).");
    }
}
