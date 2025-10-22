package pro.sky.java.course2.examinerservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.service.ExaminerServiceImpl;
import pro.sky.java.course2.examinerservice.service.JavaQuestionService;

import java.util.Collection;

@RestController
public class JavaQuestionController {
    private final JavaQuestionService javaQuestionService;
    private final ExaminerServiceImpl examinerServiceImpl;

    public JavaQuestionController(JavaQuestionService javaQuestionService, ExaminerServiceImpl examinerServiceImpl) {
        this.javaQuestionService = javaQuestionService;
        this.examinerServiceImpl = examinerServiceImpl;
    }

    @GetMapping(path = "/exam/get/{amount}")
    public Collection<Question> getQuestions(@PathVariable("amount") int amount) {
        return examinerServiceImpl.getQuestions(amount);
    }

    @GetMapping(path = "/exam/get/")
    public Collection<Question> getAllQuestions() {
        return javaQuestionService.getAll();
    }

    @GetMapping(path = "exam/java/add")
    public String addQuestionAndAnswer(@RequestParam(value = "question", required = false) String question, @RequestParam(value = "answer", required = false) String answer) {
        javaQuestionService.add(question, answer);
        return "Вопрос успешно добавлен";
    }

    @GetMapping(path = "exam/java/remove")
    public String RemoveQuestion(@RequestParam(value = "question", required = false) String question, @RequestParam(value = "answer", required = false) String answer) {
        Question Aux = new Question(question, answer);
        return javaQuestionService.remove(Aux);
    }
    @GetMapping(path = "/exam/get/random/")
    public Question getRandomQuestion() {
        return javaQuestionService.getRandomQuestion();
    }

}
