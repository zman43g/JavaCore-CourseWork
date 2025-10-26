package pro.sky.java.course2.examinerservice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.service.JavaQuestionService;

import java.util.*;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class JavaQuestionServiceTest {
    @Mock
    private Set<Question> questions;
    @InjectMocks
    private JavaQuestionService javaQuestionService;

    public Question someQuestion() {
        Question someQuestion = new Question("testQuestion", "testAnswer");
        return someQuestion;
    }

    @Test
    public void JavaQuestionServiceWhenAddCallQuestionsAdd() {
        javaQuestionService.add(someQuestion());
        Mockito.verify(questions, Mockito.atLeastOnce()).add(someQuestion());
    }

    @Test
    public void JavaQuestionServiceRemoveQuestionWhenNoSuchQuestion() {

        String result = javaQuestionService.remove(someQuestion());
        Assertions.assertEquals("Такого вопроса нет!", result);
    }

    @Test
    public void JavaQuestionServiceRemoveQuestionWhenQuestionExists() {
        when(questions.contains(someQuestion())).thenReturn(true);
        String result = javaQuestionService.remove(someQuestion());
        Assertions.assertEquals("Вопрос успешно удалён!", result);
    }


}
