package pro.sky.java.course2.examinerservice.exceptions;


public class IllegalNumberOfQuestionsException extends RuntimeException {
    public IllegalNumberOfQuestionsException(int amount) {
        super("Некорректный запрос количества вопросов " + amount);
    }
}



