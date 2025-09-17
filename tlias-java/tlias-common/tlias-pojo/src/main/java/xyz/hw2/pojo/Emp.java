package xyz.hw2.pojo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 员工实体类
 * 对应数据库中的emp表，封装员工的基本信息和关联信息
 */
@Data
public class Emp {
    // 基本信息字段
    private Integer id; // ID,主键
    private String username; // 用户名
    private String password; // 密码
    private String name; // 姓名
    private Integer gender; // 性别, 1:男, 2:女
    private String phone; // 手机号
    private Integer job; // 职位, 1:班主任,2:讲师,3:学工主管,4:教研主管,5:咨询师
    private Integer salary; // 薪资
    private String image; // 头像
    private LocalDate entryDate; // 入职日期
    private Integer deptId; // 关联的部门ID
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间

    // 关联信息字段
    // 封装部门名称 - 用于展示员工所属部门的名称
    private String deptName;
    // 封装工作经历信息 - 用于展示员工的工作经历列表
    private List<EmpExpr> exprList;
}
