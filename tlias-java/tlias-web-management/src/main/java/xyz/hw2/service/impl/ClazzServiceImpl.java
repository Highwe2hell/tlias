package xyz.hw2.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import xyz.hw2.exception.ClazzHasStudentsException;
import xyz.hw2.mapper.ClazzMapper;
import xyz.hw2.mapper.EmpMapper;
import xyz.hw2.pojo.Clazz;
import xyz.hw2.pojo.ClazzQueryParam;
import xyz.hw2.pojo.Emp;
import xyz.hw2.pojo.PageResult;
import xyz.hw2.service.ClazzService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;

    @Autowired
    private EmpMapper empMapper;

    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        LocalDate now = LocalDate.now();
        // 1.设置分页参数
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());

        // 2.执行查询
        List<Clazz> clazzList = clazzMapper.list(clazzQueryParam);

        // 遍历集合
        clazzList.forEach(clazz -> {
            Emp emp = empMapper.getById(clazz.getMasterId());
            if (emp != null) {
                clazz.setMasterName(emp.getName());
            }
            if (clazz.getBeginDate().isAfter(now)) {
                clazz.setStatus("未开课");
            } else if (clazz.getEndDate().isBefore(now)) {
                clazz.setStatus("已结课");
            } else {
                clazz.setStatus("在读中");
            }
        });

        // 3.解析查询结果，并封装
        Page<Clazz> page = (Page<Clazz>) clazzList;
        return new PageResult<Clazz>(page.getTotal(), page.getResult());
    }

    @Override
    public void save(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.getById(id);
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }

    @Override
    public void deleteById(Integer id) {
        // 检查班级是否有关联学生
        int studentCount = clazzMapper.countStudentsByClazzId(id);
        if (studentCount > 0) {
            throw new ClazzHasStudentsException("对不起, 该班级下有学生, 不能直接删除");
        }
        clazzMapper.deleteById(id);
    }

    @Override
    public List<Clazz> findAll() {
        return clazzMapper.findAll();
    }
}