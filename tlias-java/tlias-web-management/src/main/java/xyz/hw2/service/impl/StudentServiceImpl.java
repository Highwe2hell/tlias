package xyz.hw2.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import xyz.hw2.pojo.Clazz;
import xyz.hw2.pojo.PageResult;
import xyz.hw2.pojo.Student;
import xyz.hw2.pojo.StudentQueryParam;
import xyz.hw2.mapper.ClazzMapper;
import xyz.hw2.mapper.StudentMapper;
import xyz.hw2.service.StudentService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {
        // 1.设置分页参数
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());

        // 2.执行查询
        List<Student> studentList = studentMapper.list(studentQueryParam);

        // 遍历集合
        studentList.forEach(student -> {
            Clazz clazz = clazzMapper.getById(student.getClazzId());
            student.setClazzName(clazz.getName());
        });

        // 3.解析查询结果，并封装
        Page<Student> page = (Page<Student>) studentList;
        return new PageResult<Student>(page.getTotal(), page.getResult());
    }

    @Override
    public void save(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.insert(student);
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    @Override
    public void deleteById(Integer id) {
        studentMapper.deleteById(id);
    }

    @Override
    public void addViolation(Integer id, Short score) {
        studentMapper.addViolation(id, score);
    }
}
