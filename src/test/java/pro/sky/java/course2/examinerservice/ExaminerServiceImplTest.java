package pro.sky.java.course2.examinerservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.exceptions.IllegalNumberOfQuestionsException;
import pro.sky.java.course2.examinerservice.service.ExaminerServiceImpl;
import pro.sky.java.course2.examinerservice.service.JavaQuestionService;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {
    @Mock
    private Set<Question> questions;
    @Mock
    private JavaQuestionService javaQuestionService;
    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 13})
    public void ExaminerServiceWhenGetQuestionsIncorrect(int amount) {
        Question question2 = new Question("Какой язык программирования мы изучаем?", "Java");
        Set<Question> questionSet = new HashSet<>();
        questionSet.add(question2);
        Question question4 = new Question("Назовите столицу Греции", "Афины");
        questions.add(question4);
        when(javaQuestionService.getAll()).thenReturn(questionSet);
        assertThrows(IllegalNumberOfQuestionsException.class, () -> examinerService.getQuestions(amount));
    }

    @Test
    public void ExaminerServiceGetAllQuestionsStartsGetAll() {
        examinerService.getAllQuestions();
        Mockito.verify(javaQuestionService, Mockito.atLeastOnce()).getAll();
    }
}
