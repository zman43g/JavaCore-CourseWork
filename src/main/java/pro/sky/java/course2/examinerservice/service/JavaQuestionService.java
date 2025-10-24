package pro.sky.java.course2.examinerservice.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService{
    private final Set<Question> questions;

    public JavaQuestionService(Set<Question> questions) {
        this.questions = questions;
        setQuestionsAndAnswers();
    }

    public Set<Question> getQuestions() {
        return questions;
    }

    public void add(String question, String answer) {
        Question question1 = new Question(question, answer);
        questions.add(question1);
    }

    public void add(Question question) {
        questions.add(question);
    }

    public ResponseEntity<String> remove(Question question) {
        if (questions.contains(question)) {
            questions.remove(question);
            return new ResponseEntity<>("Вопрос успешно удалён!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Такого вопроса нет!",HttpStatus.BAD_REQUEST);
        }
    }

    public Collection<Question> getAll() {
        return questions;
    }

    private void setQuestionsAndAnswers() {
        Question question1 = new Question("Кто был первым президентом РФ?", "Ельцын");
        questions.add(question1);
        Question question2 = new Question("Какой язык программирования мы изучаем?", "Java");
        questions.add(question2);
        Question question3 = new Question("В каком году началась Великая Отечественная Война?", "1941");
        questions.add(question3);
        Question question4 = new Question("Назовите столицу Греции", "Афины");
        questions.add(question4);
        Question question5 = new Question("В каком фильме Леонид Куравлёв исполняет роль cлесаря-сантехника?", "Афоня");
        questions.add(question5);
    }

    public Question getRandomQuestion() {
        Random random = new Random();
        int randomNumber = random.nextInt(questions.size());
        Collection<Question> auxSet = new HashSet<>();
        List<Question> currentQuestions = new ArrayList<>(questions);
        return currentQuestions.get(randomNumber);
    }
}

