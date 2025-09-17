package xyz.hw2.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 部门实体类
 * 对应数据库中的dept表，封装部门的基本信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dept {
    private Integer id; // 部门唯一标识符
    private String name; // 部门名称
    private LocalDateTime createTime; // 部门创建时间
    private LocalDateTime updateTime; // 部门信息更新时间
}
