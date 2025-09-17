package xyz.hw2.mapper;

import org.apache.ibatis.annotations.*;
import xyz.hw2.pojo.Clazz;
import xyz.hw2.pojo.ClazzQueryParam;

import java.util.List;

@Mapper
public interface ClazzMapper {
    public List<Clazz> list(ClazzQueryParam clazzQueryParam);


    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Clazz clazz);

    Clazz getById(Integer id);

    void update(Clazz clazz);

    void deleteById(Integer id);

    // 添加检查班级是否有关联学生的方法
    @Select("select count(*) from student where clazz_id = #{clazzId}")
    int countStudentsByClazzId(Integer clazzId);

    @Select("select id, name, room, begin_date, end_date, master_id, subject, create_time, update_time from clazz order by update_time desc")
    List<Clazz> findAll();
}
