package xyz.hw2.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class ClazzQueryParam {
    private Integer page = 1; // 当前页码，默认为第1页
    private Integer pageSize = 10; // 每页显示记录数，默认为10条
    private String name; // 班级名称，用于模糊查询

    // 开课时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;

    // 结课时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;
}
