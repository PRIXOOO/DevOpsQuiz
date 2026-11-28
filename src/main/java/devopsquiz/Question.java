package devopsquiz;


import java.util.Arrays;

public class Question {
    private final String category;
    private final String prompt;
    private final String[] choices;
    private final char correctAnswer;

    public Question(String category, String prompt, String[] choices, char correctAnswer) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("La catégorie ne peut pas être vide.");
        }
        if (prompt == null || prompt.isBlank()) {
            throw new IllegalArgumentException("L'énoncé de la question ne peut pas être vide.");
        }
        if (choices == null || choices.length != 4) {
            throw new IllegalArgumentException("Une question doit contenir exactement 4 choix (A, B, C, D).");
        }
        for (String choice : choices) {
            if (choice == null || choice.isBlank()) {
                throw new IllegalArgumentException("Aucun choix ne peut être vide.");
            }
        }
        char normalized = Character.toUpperCase(correctAnswer);
        if (normalized < 'A' || normalized > 'D') {
            throw new IllegalArgumentException("La bonne réponse doit être A, B, C ou D.");
        }

        this.category = category.trim();
        this.prompt = prompt.trim();
        this.choices = Arrays.copyOf(choices, choices.length);
        this.correctAnswer = normalized;
    }

    public String getCategory() {
        return category;
    }

    public String getPrompt() {
        return prompt;
    }

    public String[] getChoices() {
        return Arrays.copyOf(choices, choices.length);
    }

    public char getCorrectAnswer() {
        return correctAnswer;
    }

    public boolean isCorrect(char answer) {
        return Character.toUpperCase(answer) == this.correctAnswer;
    }

    public boolean isCorrect(String answer) {
        if (answer == null) {
            return false;
        }
        String trimmed = answer.trim();
        if (trimmed.length() != 1) {
            return false;
        }
        return isCorrect(trimmed.charAt(0));
    }

    public String formatForDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(category).append("] ").append(prompt).append("\n");
        char option = 'A';
        for (String choice : choices) {
            sb.append("  ").append(option).append(") ").append(choice).append("\n");
            option++;
        }
        return sb.toString();
    }
}
