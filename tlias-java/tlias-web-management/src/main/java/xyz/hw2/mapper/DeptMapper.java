package xyz.hw2.mapper;

import org.apache.ibatis.annotations.*;
import xyz.hw2.anno.Log;
import xyz.hw2.pojo.Dept;

import java.util.List;

/**
 * 部门数据访问接口
 * 用于操作部门表(dept)的相关数据
 */
@Mapper
public interface DeptMapper {
    /**
     * 查询所有部门信息
     * 按照更新时间降序排列
     *
     * @return 部门列表，包含部门的id、名称、创建时间和更新时间
     */
    // 方式一：手动结果映射（已注释）
    // 使用@Results注解手动映射数据库字段与实体类属性的对应关系
    // 适用于数据库字段名与实体类属性名不一致的情况
    // @Results({
    //     @Result(column = "create_time", property = "createTime"),
    //     @Result(column = "update_time", property = "updateTime")
    // })

    // 方式二：起别名（已注释）
    // 在SQL语句中使用AS关键字为字段起别名，使其与实体类属性名一致
    // 这种方式在SQL层面解决字段名不匹配问题
    // @Select("select id, name, create_time createTtme, update_time updateTime from dept order by update_time desc")

    // 方式三：使用驼峰命名自动映射（当前使用）
    // MyBatis会自动将下划线命名的数据库字段映射到驼峰命名的Java属性
    // 需要在配置文件中开启mapUnderscoreToCamelCase=true
    @Select("select id, name, create_time, update_time from dept order by update_time desc")
    List<Dept> findAll();

    /**
     * 根据id删除部门信息
     *
     * @param id 部门ID
     */
    @Log
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    /**
     * 添加部门信息
     *
     * @param dept 部门对象，包含部门名称和时间信息
     */
    @Log
    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    void insert(Dept dept);

    /**
     * 根据ID查询部门信息
     *
     * @param id 部门ID
     * @return Dept 部门对象
     */
    @Select("select id, name, create_time, update_time from dept where id = #{id}")
    Dept getById(Integer id);

    /**
     * 更新部门信息
     *
     * @param dept 部门对象，包含需要更新的部门信息
     */
    @Log
    @Update("update dept set name = #{name}, update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);
}
