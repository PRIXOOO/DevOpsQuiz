package devopsquiz;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class QuizService {
    public static final int DEFAULT_QUIZ_SIZE = 10;
    private final List<Question> questionBank;

    public QuizService(List<Question> questionBank) {
        if (questionBank == null || questionBank.isEmpty()) {
            throw new IllegalArgumentException("La banque de questions ne peut pas être vide.");
        }
        this.questionBank = new ArrayList<>(questionBank);
    }

    // Utile pour le menu de M1 (#7) : liste les catégories disponibles sans doublons
    public List<String> getAvailableCategories() {
        Set<String> categories = new LinkedHashSet<>();
        for (Question q : questionBank) {
            categories.add(q.getCategory());
        }
        return new ArrayList<>(categories);
    }

    // F2 : Mode Général (jusqu'à 10 questions)
    public List<Question> getGeneralQuiz() {
        int size = Math.min(DEFAULT_QUIZ_SIZE, questionBank.size());
        return getGeneralQuiz(size);
    }

    public List<Question> getGeneralQuiz(int limit) {
        if(limit<=0 || limit>questionBank.size()) throw new IllegalArgumentException("Le nombre de questions doit être supérieur à zéro.");
        return new ArrayList<>(questionBank.subList(0, limit)); //ici on prends les questions de 0 à la limite.
    }

    // F2 : Mode Catégorie (filtre par thème, plafonné au nombre dispo ou à 10)
    public List<Question> getCategoryQuiz(String category) {
        int size = Math.min(DEFAULT_QUIZ_SIZE, questionBank.size());
        return getCategoryQuiz(category, size);
    }

    public List<Question> getCategoryQuiz(String category, int limit) {
        if (category == null || category.isBlank()) throw new IllegalArgumentException("La catégorie ne peut pas être vide.");
        if(limit<=0 || limit>questionBank.size()) throw new IllegalArgumentException("Le nombre de questions doit être supérieur à zéro.");
        List<Question> filtered = new ArrayList<>(); //on va mettre les questions qui appartiennent à la catégorie dans filtered
        String target = category.trim();
        for (Question q : questionBank) {
            if (q.getCategory().equalsIgnoreCase(target)) { //ici on compte pas les catégorie ex: Linux et linux comme différentes, on les considère comme la même catégorie
                filtered.add(q);
                if (filtered.size() == limit) {
                    break;
                }
            }
        }
        return filtered;
    }

    // Vérifie une réponse utilisateur via la méthode de Question.java
    public boolean checkAnswer(Question question, String userAnswer) {
        if (question == null) {
            return false;
        }
        return question.isCorrect(userAnswer);
    }

    // F3 : Calcule le score total sur une série de questions/réponses (pratique pour JUnit)
    public int calculateScore(List<Question> questions, List<String> userAnswers) {
        if (questions == null || userAnswers == null || questions.size() != userAnswers.size()) {
            throw new IllegalArgumentException("Le nombre de réponses doit correspondre au nombre de questions.");
        }
        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (checkAnswer(questions.get(i), userAnswers.get(i))) {
                score++;
            }
        }
        return score;
    }

    // F3 : Pourcentage de réussite
    public double calculatePercentage(int score, int totalQuestions) {
        if (totalQuestions <= 0) throw new IllegalArgumentException("Le nombre total de questions doit être strictement positif.");
        if (score < 0 || score > totalQuestions) {
            throw new IllegalArgumentException(
                    "Le score doit être compris entre 0 et " + totalQuestions + "."
            );
        }
        return (score * 100.0) / totalQuestions;
    }

    // F3 : Message personnalisé selon le pourcentage
    public String getFeedbackMessage(int score, int totalQuestions) {
        double percentage = calculatePercentage(score, totalQuestions);
        if (percentage >= 80.0) {
            return "Excellent travail ! Tu maîtrises bien les notions DevOps.";
        } else if (percentage >= 50.0) {
            return "Bon niveau ! Encore quelques révisions pour tout maîtriser.";
        } else {
            return "Courage ! Reprends les bases du cours et retente ta chance.";
        }
    }

    // F3 : Bilan complet prêt à afficher dans la console par M1
    public String buildSummary(int score, int totalQuestions) {
        double percentage = calculatePercentage(score, totalQuestions);
        return "Score : " + score + "/" + totalQuestions + " (" + percentage + "%)\n" + getFeedbackMessage(score, totalQuestions);
    }
}
