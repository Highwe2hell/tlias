package xyz.hw2.exception;

/**
 * 班级有关联学生时的自定义异常
 */
public class ClazzHasStudentsException extends RuntimeException {
    public ClazzHasStudentsException(String message) {
        super(message);
    }
}
