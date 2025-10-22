package pro.sky.java.course2.examinerservice.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.exceptions.IllegalNumberOfQuestionsException;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final JavaQuestionService javaQuestionService;

    public ExaminerServiceImpl(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {

        Collection<Question> auxSet = new HashSet<>();
        List<Question> currentQuestions = new ArrayList<>(getAllQuestions());
        if (amount > currentQuestions.size() || amount < 1) {
            throw new IllegalNumberOfQuestionsException(amount);
        }
        int i = 0;
        List<Integer> questionNumbers = new ArrayList<>();
        do {
            int maxValue = currentQuestions.toArray().length;
            int randomValue = (int) (Math.random() * (maxValue));
            if (!questionNumbers.contains(randomValue)) {
                questionNumbers.add(randomValue);
                i++;
                auxSet.add(currentQuestions.get(randomValue));
            }
        } while (i < amount);
        return auxSet;
    }

    @Override
    public Collection<Question> getAllQuestions() {
        return javaQuestionService.getAll();
    }

}
