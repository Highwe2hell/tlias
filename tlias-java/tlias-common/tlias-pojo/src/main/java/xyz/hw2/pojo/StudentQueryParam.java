package xyz.hw2.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentQueryParam {
    private Integer page = 1; // 当前页码，默认为第1页
    private Integer pageSize = 10; // 每页显示记录数，默认为10条
    private String name;
    private Integer degree;
    private Integer clazzId;

    private String clazzName;
}
