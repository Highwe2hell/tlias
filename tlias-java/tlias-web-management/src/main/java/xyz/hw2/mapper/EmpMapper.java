package xyz.hw2.mapper;

import org.apache.ibatis.annotations.*;
import xyz.hw2.pojo.Emp;
import xyz.hw2.pojo.EmpQueryParam;

import java.util.List;
import java.util.Map;

/**
 * 员工数据访问接口
 * 用于操作员工表(emp)和关联的部门信息的相关数据
 */
@Mapper
public interface EmpMapper {
//    /**
//     * 查询总记录数 - 分页查询的第一步
//     * 通过左连接部门表统计员工总数，确保即使没有部门信息的员工也会被统计
//     *
//     * @return Long 员工总记录数
//     */
//    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
//    public Long count();
//
//    /**
//     * 分页查询员工列表 - 使用limit进行分页
//     * 关联查询部门信息，按更新时间降序排列
//     *
//     * @param start 起始记录位置（从0开始）
//     * @param pageSize 每页显示记录数
//     * @return List<Emp> 员工列表
//     */
//    @Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id " +
//            "order by e.update_time desc limit #{start}, #{pageSize}")
//    public List<Emp> list(Integer start, Integer pageSize);

    // /**
    //  * 条件查询员工列表 - 使用多个参数进行条件过滤
    //  * 支持按姓名模糊查询、性别筛选、入职日期范围查询
    //  *
    //  * @param name 员工姓名（模糊查询）
    //  * @param gender 员工性别
    //  * @param begin 入职日期起始时间
    //  * @param end 入职日期结束时间
    //  * @return List<Emp> 符合条件的员工列表
    //  */
    // @Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc")
    // public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

    /**
     * 条件查询员工列表 - 使用封装的查询参数对象
     * 支持分页和多种条件过滤，提高代码可读性和维护性
     * 具体SQL实现在XML映射文件中定义
     *
     * @param empQueryParam 封装的查询参数对象
     * @return List<Emp> 符合条件的员工列表
     */
    public List<Emp> list(EmpQueryParam empQueryParam);

    /**
     * 插入员工信息
     * 使用@Options注解获取数据库生成的主键值，并设置到实体对象的id属性中
     *
     * @param emp 员工对象，包含员工的详细信息
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")   // 获取生成的主键
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values (#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    void insert(Emp emp);

    /**
     * 根据ID列表批量删除员工的基本信息
     * 通过传入的员工ID列表，一次性删除多个员工记录
     * 具体SQL实现在XML映射文件中定义
     *
     * @param ids 员工ID列表
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 根据ID查询员工详细信息
     * 具体SQL实现在XML映射文件中定义
     *
     * @param id 员工ID
     * @return Emp 员工对象
     */
    Emp getById(Integer id);

    /**
     * 根据ID更新员工信息
     * 具体SQL实现在XML映射文件中定义
     *
     * @param emp 员工对象，包含员工ID和要更新的字段信息
     */
    void updateById(Emp emp);

    /**
     * 查询员工职位数据统计信息
     * 返回职位名称和职位数量
     *
     * @return List<Map<String, Object>> 职位数据列表
     */
    @MapKey("pos")
    List<Map<String, Object>> countEmpJobData();

    /**
     * 统计员工性别数据
     * 返回性别名称和员工数量
     *
     * @return List<Map<String, Object>> 性别数据列表
     */
    @MapKey("name")
    List<Map<String, Object>> countEmpGenderData();

    List<Emp> findAll();

    /**
     * 根据部门ID查询该部门下的员工数量
     *
     * @param deptId 部门ID
     * @return 员工数量
     */
    @Select("select count(*) from emp where dept_id = #{deptId}")
    int countByDeptId(Integer deptId);

    @Select("select id, username, name from emp where username = #{username} and password = #{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}
