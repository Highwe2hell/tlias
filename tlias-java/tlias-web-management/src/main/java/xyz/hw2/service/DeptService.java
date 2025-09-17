package xyz.hw2.service;

import xyz.hw2.pojo.Dept;

import java.util.List;

/**
 * 部门服务接口
 * 定义部门相关的业务逻辑方法
 */
public interface DeptService {
    /**
     * 查询所有部门信息
     *
     * @return List<Dept> 部门列表
     */
    List<Dept> findAll();

    /**
     * 根据ID删除部门信息
     *
     * @param id 部门ID
     */
    void deleteById(Integer id);

    /**
     * 添加部门信息
     *
     * @param dept 部门对象
     */
    void add(Dept dept);

    /**
     * 根据ID查询部门信息
     *
     * @param id 部门ID
     * @return Dept 部门对象
     */
    Dept getById(Integer id);

    /**
     * 更新部门信息
     *
     * @param dept 部门对象
     */
    void update(Dept dept);
}
