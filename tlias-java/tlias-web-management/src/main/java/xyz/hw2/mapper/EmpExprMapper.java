package xyz.hw2.mapper;

import org.apache.ibatis.annotations.Mapper;
import xyz.hw2.pojo.EmpExpr;

import java.util.List;

/**
 * 员工工作经历数据访问接口
 * 用于操作员工工作经历表(emp_expr)的相关数据
 */
@Mapper
public interface EmpExprMapper {
    /**
     * 批量插入员工工作经历信息
     * 用于一次性插入多个员工的工作经历记录，提高数据插入效率
     *
     * @param exprList 员工工作经历对象列表
     */
    void insertBatch(List<EmpExpr> exprList);

    /**
     * 根据员工ID列表批量删除员工工作经历信息
     * 当员工被删除时，同时删除其关联的工作经历记录，保证数据一致性
     *
     * @param empIds 员工ID列表
     */
    void deleteByEmpIds(List<Integer> empIds);
}
