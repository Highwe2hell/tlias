package xyz.hw2.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import xyz.hw2.pojo.*;
import xyz.hw2.mapper.EmpExprMapper;
import xyz.hw2.mapper.EmpMapper;
import xyz.hw2.service.EmpLogService;
import xyz.hw2.service.EmpService;
import xyz.hw2.utils.JwtUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 员工服务实现类
 * 实现员工相关的业务逻辑处理
 */
@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogService empLogService;

//    /**
//     * 分页查询员工信息 - 方式一：手动计算分页参数
//     * 先查询总记录数，再根据页码和每页大小查询具体数据
//     *
//     * @param page 当前页码
//     * @param pageSize 每页显示记录数
//     * @return PageResult<Emp> 分页结果对象
//     */
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
//        // 1.调用mapper，查询总记录数
//        Long total = empMapper.count();
//
//        // 2.调用mapper，查询结果列表
//        Integer start = (page - 1) * pageSize;
//        List<Emp> rows = empMapper.list(start, pageSize);
//
//        // 3.封装结果
//        return new PageResult<Emp>(total, rows);
//    }

//    /**
//     * 分页查询员工信息 - 方式二：使用PageHelper分页插件
//     * 通过PageHelper自动处理分页逻辑
//     *
//     * @param page 当前页码
//     * @param pageSize 每页显示记录数
//     * @param name 员工姓名（模糊查询）
//     * @param gender 员工性别
//     * @param begin 入职日期起始时间
//     * @param end 入职日期结束时间
//     * @return PageResult<Emp> 分页结果对象
//     */
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize,
//                                String name, Integer gender,
//                                LocalDate begin, LocalDate end) {
//        // 1.设置分页参数
//        PageHelper.startPage(page, pageSize);
//
//        // 2.执行查询
//        List<Emp> empList = empMapper.list(name, gender, begin, end);
//
//        // 3.解析查询结果，并封装
//        Page<Emp> p = (Page<Emp>) empList;
//        return new PageResult<Emp>(p.getTotal(), p.getResult());
//    }

    /**
     * 分页查询员工信息 - 方式三：使用封装的查询参数对象
     * 通过PageHelper自动处理分页逻辑，使用EmpQueryParam对象封装查询参数
     *
     * @param empQueryParam 封装的查询参数对象
     * @return PageResult<Emp> 分页结果对象
     */
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        // 1.设置分页参数
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());

        // 2.执行查询
        List<Emp> empList = empMapper.list(empQueryParam);

        // 3.解析查询结果，并封装
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }

    /**
     * 保存员工信息
     * 包括员工基本信息和工作经历信息，使用事务确保数据一致性
     * 无论操作成功与否都会记录操作日志
     *
     * @param emp 员工对象，包含基本信息和工作经历列表
     */
    @Override
    @Transactional(rollbackFor = {Exception.class})  // 开启事务，出现异常时回滚
    public void save(Emp emp) {
        try {
            // 1.保存员工基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            // 2.保存员工工作经历信息
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)) {
                // 遍历集合，设置员工id
                exprList.forEach(empExpr -> {
                    empExpr.setEmpId(emp.getId());
                });
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            // 记录操作日志
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "新增员工：" + emp);
            empLogService.insertLog(empLog);
        }
    }

    /**
     * 批量删除员工
     * 同时删除员工基本信息和关联的工作经历信息，使用事务确保数据一致性
     *
     * @param ids 员工ID列表
     */
    @Override
    @Transactional(rollbackFor = {Exception.class}) // 开启事务，出现异常时回滚
    public void delete(List<Integer> ids) {
        // 1.删除员工基本信息
        empMapper.deleteByIds(ids);

        // 2.删除员工工作经历信息
        empExprMapper.deleteByEmpIds(ids);
    }

    /**
     * 根据ID查询员工详细信息
     *
     * @param id 员工ID
     * @return Emp 员工对象
     */
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public void update(Emp emp) {
        // 1.根据ID修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);

        // 2.根据ID修改员工工作经历信息
        // 2.1 先删除
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        // 2.2 再添加
        List<EmpExpr> exprList = emp.getExprList();
        if (!CollectionUtils.isEmpty(exprList)) {
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public List<Emp> findAll() {
        return empMapper.findAll();
    }

    @Override
    public LoginInfo login(Emp emp) {
        // 1.调用mapper，查询员工信息
        Emp empInfo = empMapper.selectByUsernameAndPassword(emp);
        // 2.判断员工是否存在，存在则返回员工信息
        if (empInfo != null) {
            log.debug("员工登录成功：{}", empInfo);
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", empInfo.getId());
            claims.put("username", empInfo.getUsername());
            String jwt = JwtUtils.generateToken(claims);
            return new LoginInfo(empInfo.getId(), empInfo.getUsername(), empInfo.getName(), jwt);
        }
        // 3.如果不存在，则返回null
        return null;
    }
}