package xyz.hw2.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import xyz.hw2.exception.DeptHasEmployeesException;
import xyz.hw2.mapper.DeptMapper;
import xyz.hw2.mapper.EmpMapper;
import xyz.hw2.pojo.Dept;
import xyz.hw2.service.DeptService;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 部门管理服务实现类
 * 实现部门相关的业务逻辑处理
 */
@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private EmpMapper empMapper;

    /**
     * 查询所有部门信息
     * 调用数据访问层获取完整的部门列表
     *
     * @return 部门信息列表
     */
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    /**
     * 根据ID删除部门信息
     * 调用数据访问层执行删除操作
     *
     * @param id 部门ID
     */
    @Override
    public void deleteById(Integer id) {
        // 检查部门下是否有员工
        int employeeCount = empMapper.countByDeptId(id);
        if (employeeCount > 0) {
            throw new DeptHasEmployeesException("对不起，当前部门下有员工，不能直接删除！");
        }
        deptMapper.deleteById(id);
    }

    /**
     * 添加部门信息
     * 自动补全创建时间和更新时间，然后调用数据访问层执行插入操作
     *
     * @param dept 部门对象
     */
    @Override
    public void add(Dept dept) {
        // 1.补全基础属性 - createTime, updateTime
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());

        // 2.调用数据访问层
        deptMapper.insert(dept);
    }

    /**
     * 根据ID查询部门信息
     * 调用数据访问层执行查询操作
     *
     * @param id 部门ID
     * @return Dept 部门对象
     */
    @Override
    public Dept getById(Integer id) {
        return deptMapper.getById(id);
    }

    /**
     * 更新部门信息
     * 自动补全更新时间，然后调用数据访问层执行更新操作
     *
     * @param dept 部门对象
     */
    @Override
    public void update(Dept dept) {
        // 1.补全基础属性 - updateTime
        dept.setUpdateTime(LocalDateTime.now());

        // 2.调用数据访问层
        deptMapper.update(dept);
    }
}
