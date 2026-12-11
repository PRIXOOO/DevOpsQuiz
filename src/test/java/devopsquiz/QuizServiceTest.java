package devopsquiz;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

        assertEquals(99, score);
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

    @ParameterizedTest
    @MethodSource("categories")
    void categoryQuizDrawsTenDistinctQuestionsFromSelectedTheme(String category) {
        QuizService service = new QuizService(QuestionBank.getAllQuestions());

        List<Question> quiz = service.getShuffledCategoryQuiz(category);

        assertEquals(10, quiz.size());
        assertEquals(10, quiz.stream().map(Question::getPrompt).distinct().count());
        assertTrue(quiz.stream().allMatch(question -> category.equals(question.getCategory())));
    }

    @Test
    void generalQuizDrawsTenDistinctQuestionsFromFullBank() {
        List<Question> bank = QuestionBank.getAllQuestions();
        QuizService service = new QuizService(bank);

        List<Question> quiz = service.getGeneralQuiz();

        assertEquals(10, quiz.size());
        assertEquals(10, quiz.stream().map(Question::getPrompt).distinct().count());
        assertTrue(bank.containsAll(quiz));
    }

    @Test
    void questionBankContainsNoDuplicatePrompts() {
        List<Question> bank = QuestionBank.getAllQuestions();

        assertEquals(bank.size(), bank.stream().map(Question::getPrompt).distinct().count());
    }

    private static Stream<String> categories() {
        return QuestionBank.CATEGORIES.stream();
    }

    private static Question question(String category, String prompt, char correctAnswer) {
        return new Question(category, prompt, new String[]{"Choix A", "Choix B", "Choix C", "Choix D"}, correctAnswer);
    }
}
