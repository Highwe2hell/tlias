// GlobalExceptionHandler.java
package xyz.hw2.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import xyz.hw2.pojo.Result;

/**
 * 全局异常处理器
 * 统一处理系统中未被捕获的异常，提供友好的错误响应
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * 处理通用异常
     * 捕获所有未被特定异常处理器处理的Exception及其子类异常
     *
     * @param e 异常对象
     * @return Result 统一响应结果，包含错误信息
     */
    @ExceptionHandler
    public Result handleException(Exception e) {
        // 记录详细的异常信息，便于后端排查问题
        log.error("系统发生未预期异常: {}", e.getMessage(), e);
        // 返回给前端的友好提示信息
        return Result.error("系统繁忙，请稍后再试！");
    }

    /**
     * 处理数据库重复键异常
     * 专门处理DuplicateKeyException异常，通常由违反唯一约束引起
     * 解析异常信息，提取重复的值并返回友好的错误提示
     *
     * @param e DuplicateKeyException异常对象
     * @return Result 统一响应结果，包含具体的重复值信息
     */
    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e) {
        // 记录详细的数据库异常信息，便于后端排查问题
        log.error("数据库操作违反唯一约束: {}", e.getMessage(), e);

        // 获取数据库操作违反唯一约束的异常信息
        String message = e.getMessage();
        int i = message.indexOf("Duplicate entry");
        String errMsg = message.substring(i);
        String[] arr = errMsg.split(" ");

        // 提取重复的值并返回给前端友好的提示信息
        String duplicateValue = arr[2];
        String friendlyMessage = "数据冲突: " + duplicateValue.replace("'", "") + "已存在";
        return Result.error(friendlyMessage);
    }

    /**
     * 处理班级有关联学生的异常
     *
     * @param e ClazzHasStudentsException异常对象
     * @return Result 统一响应结果，包含错误信息
     */
    @ExceptionHandler
    public Result handleClazzHasStudentsException(ClazzHasStudentsException e) {
        log.warn("尝试删除有关联学生的班级: {}", e.getMessage());
        return Result.error(e.getMessage());
    }

    /**
     * 处理部门有关联员工的异常
     *
     * @param e DeptHasEmployeesException异常对象
     * @return Result 统一响应结果，包含错误信息
     */
    @ExceptionHandler
    public Result handleDeptHasEmployeesException(DeptHasEmployeesException e) {
        log.warn("尝试删除有关联员工的部门: {}", e.getMessage());
        return Result.error(e.getMessage());
    }
}
