package xyz.hw2.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import xyz.hw2.pojo.Emp;
import xyz.hw2.pojo.OperateLog;
import xyz.hw2.pojo.OperateLogQueryParam;
import xyz.hw2.pojo.PageResult;
import xyz.hw2.mapper.EmpMapper;
import xyz.hw2.mapper.OperateLogMapper;
import xyz.hw2.service.OperateLogService;

import java.util.List;

@Service
public class OperateLogServiceImpl implements OperateLogService {
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Autowired
    private EmpMapper empMapper;

    @Override
    public PageResult<OperateLog> page(OperateLogQueryParam operateLogQueryParam) {
        // 1.设置分页参数
        PageHelper.startPage(operateLogQueryParam.getPage(), operateLogQueryParam.getPageSize());

        // 2.执行查询
        List<OperateLog> operateLogList = operateLogMapper.list(operateLogQueryParam);

        for (OperateLog operateLog : operateLogList) {
            Emp emp = empMapper.getById(operateLog.getOperateEmpId());
            operateLog.setOperateEmpName(emp.getName());
        }

        // 3.解析查询结果，并封装
        Page<OperateLog> page = (Page<OperateLog>) operateLogList;
        return new PageResult<OperateLog>(page.getTotal(), page.getResult());
    }
}
