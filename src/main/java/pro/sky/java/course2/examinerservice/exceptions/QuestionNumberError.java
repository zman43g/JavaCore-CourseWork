package pro.sky.java.course2.examinerservice.exceptions;

public class QuestionNumberError {
    private final String code;
    private final String message;

    public QuestionNumberError(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

}
