package pro.sky.java.course2.examinerservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import pro.sky.java.course2.examinerservice.exceptions.IllegalNumberOfQuestionsException;
import pro.sky.java.course2.examinerservice.exceptions.QuestionNumberError;

@ControllerAdvice
public class ExamControllerAdvice {

    @ExceptionHandler(IllegalNumberOfQuestionsException.class)
    public ResponseEntity<QuestionNumberError> noSuchProductHandler(IllegalNumberOfQuestionsException e) {
        QuestionNumberError questionNumberError = new QuestionNumberError("BAD_REQUEST", e.getMessage());

        return new ResponseEntity<>(questionNumberError, HttpStatus.BAD_REQUEST);
    }
}

