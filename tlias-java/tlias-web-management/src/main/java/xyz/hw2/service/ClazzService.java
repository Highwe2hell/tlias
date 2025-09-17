package xyz.hw2.service;

import xyz.hw2.pojo.Clazz;
import xyz.hw2.pojo.ClazzQueryParam;
import xyz.hw2.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    void save(Clazz clazz);

    Clazz getById(Integer id);

    void update(Clazz clazz);

    void deleteById(Integer id);

    List<Clazz> findAll();
}
