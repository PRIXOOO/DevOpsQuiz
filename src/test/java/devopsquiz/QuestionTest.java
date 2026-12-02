package devopsquiz;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuestionTest {

    private Question createSampleQuestion() {
        return new Question(
                "Git",
                "Quelle commande crée une nouvelle branche ?",
                new String[]{"git init", "git branch", "git push", "git status"},
                'B'
        );
    }

    @Test
    @DisplayName("1. Bonne réponse : validation en majuscule, minuscule et avec espaces")
    void testBonneReponse() {
        Question q = createSampleQuestion();

        assertTrue(q.isCorrect('B'));
        assertTrue(q.isCorrect("b"));
        assertTrue(q.isCorrect(" B "));
    }

    @Test
    @DisplayName("2. Mauvaise réponse : rejet d'une proposition incorrecte")
    void testMauvaiseReponse() {
        Question q = createSampleQuestion();

        assertFalse(q.isCorrect('A'));
        assertFalse(q.isCorrect('C'));
        assertFalse(q.isCorrect("d"));
    }

    @Test
    @DisplayName("3. Saisie invalide : rejet des entrées hors A-D, vides ou non numériques")
    void testSaisieInvalide() {
        Question q = createSampleQuestion();

        assertFalse(DevOpsQuizApp.isValidQuizAnswer("E"));
        assertFalse(DevOpsQuizApp.isValidQuizAnswer("12"));
        assertFalse(DevOpsQuizApp.isValidQuizAnswer(""));
        assertFalse(DevOpsQuizApp.isValidQuizAnswer(null));
        assertFalse(q.isCorrect("Z"));

        assertNotEquals(1, DevOpsQuizApp.parseMenuChoice("abc"));
        assertNotEquals(1, DevOpsQuizApp.parseThemeChoice("xyz"));
    }
}
