package devopsquiz;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class QuizServiceTest {

    @Test
    void calculatesScoreAndPercentage() {
        List<Question> questions = List.of(
                question("Linux", "Question 1", 'A'),
                question("Git", "Question 2", 'B'),
                question("Docker", "Question 3", 'C')
        );
        QuizService service = new QuizService(questions);

        int score = service.calculateScore(questions, List.of("A", "A", "C"));

        assertEquals(2, score);
        assertEquals(200.0 / 3.0, service.calculatePercentage(score, questions.size()), 1e-9);
    }

    @Test
    void filtersQuestionsByCategoryIgnoringCase() {
        Question linux1 = question("Linux", "Question Linux 1", 'A');
        Question git = question("Git", "Question Git", 'B');
        Question linux2 = question("Linux", "Question Linux 2", 'C');
        QuizService service = new QuizService(List.of(linux1, git, linux2));

        assertEquals(List.of(linux1, linux2), service.getCategoryQuiz("lInUx"));
    }

    private static Question question(String category, String prompt, char correctAnswer) {
        return new Question(category, prompt, new String[]{"Choix A", "Choix B", "Choix C", "Choix D"}, correctAnswer);
    }
}
