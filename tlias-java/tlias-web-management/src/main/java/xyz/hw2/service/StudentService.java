package xyz.hw2.service;

import xyz.hw2.pojo.PageResult;
import xyz.hw2.pojo.Student;
import xyz.hw2.pojo.StudentQueryParam;

public interface StudentService {
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    void save(Student student);

    Student getById(Integer id);

    void update(Student student);

    void deleteById(Integer id);

    void addViolation(Integer id, Short score);
}
