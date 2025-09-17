package xyz.hw2.pojo;

import lombok.Data;

@Data
public class OperateLogQueryParam {
    private Integer page = 1; // 当前页码，默认为第1页
    private Integer pageSize = 10; // 每页显示记录数，默认为10条
}
