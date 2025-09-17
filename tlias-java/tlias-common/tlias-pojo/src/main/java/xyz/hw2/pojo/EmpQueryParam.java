package xyz.hw2.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 员工查询参数封装类
 * 用于封装员工分页查询和条件查询的参数
 */
@Data
public class EmpQueryParam {
    private Integer page = 1; // 当前页码，默认为第1页
    private Integer pageSize = 10; // 每页显示记录数，默认为10条
    private String name; // 员工姓名，用于模糊查询
    private Integer gender; // 员工性别，1表示男，2表示女

    // 入职日期起始时间
    // 使用@DateTimeFormat注解指定日期格式为"yyyy-MM-dd"
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;

    // 入职日期结束时间
    // 使用@DateTimeFormat注解指定日期格式为"yyyy-MM-dd"
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;
}
