package xyz.hw2.service;

import xyz.hw2.pojo.Emp;
import xyz.hw2.pojo.EmpQueryParam;
import xyz.hw2.pojo.LoginInfo;
import xyz.hw2.pojo.PageResult;

import java.util.List;

/**
 * 员工服务接口
 * 定义员工相关的业务逻辑方法
 */
public interface EmpService {
    /**
     * 分页查询员工
     *
     * @param empQueryParam 封装的查询参数对象，包含分页参数和查询条件
     * @return PageResult<Emp> 分页结果对象，包含总记录数和当前页的员工列表
     */
//    PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    /**
     * 保存员工信息
     *
     * @param emp 员工对象
     */
    void save(Emp emp);

    /**
     * 批量删除员工
     *
     * @param ids 员工ID列表
     */
    void delete(List<Integer> ids);

    /**
     * 根据ID查询员工详细信息
     *
     * @param id 员工ID
     * @return Emp 员工对象
     */
    // 根据ID查询员工
    Emp getInfo(Integer id);

    /**
     * 修改员工信息
     *
     * @param emp
     */
    void update(Emp emp);

    List<Emp> findAll();

    LoginInfo login(Emp emp);
}
