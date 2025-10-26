package pro.sky.java.course2.examinerservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.service.ExaminerService;
import pro.sky.java.course2.examinerservice.service.QuestionService;

import java.util.Collection;
import java.util.Objects;

@RestController
public class JavaQuestionController {
    private final QuestionService questionService;

    public JavaQuestionController(QuestionService questionService, ExaminerService examinerService) {
        this.questionService = questionService;
    }

    @GetMapping(path = "/exam/get")
    public Collection<Question> getAllQuestions() {
        return questionService.getAll();
    }

    @GetMapping(path = "/exam/java/add")
    public ResponseEntity<String> addQuestionAndAnswer(@RequestParam(value = "question", required = false) String question, @RequestParam(value = "answer", required = false) String answer) {
        questionService.add(question, answer);
        return new ResponseEntity<>("Вопрос успешно добавлен!", HttpStatus.OK);
    }

    @GetMapping(path = "/exam/java/remove")
    public ResponseEntity<String> removeQuestion(@RequestParam(value = "question", required = false) String question, @RequestParam(value = "answer", required = false) String answer) {
        Question aux = new Question(question, answer);
        if (Objects.equals(questionService.remove(aux), "Вопрос успешно удалён!"))
            return new ResponseEntity<>(questionService.remove(aux), HttpStatus.OK);
        else return new ResponseEntity<>(questionService.remove(aux), HttpStatus.BAD_REQUEST);
    }

    @GetMapping(path = "/exam/get/random")
    public Question getRandomQuestion() {
        return questionService.getRandomQuestion();
    }
}
