package xyz.hw2.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import xyz.hw2.mapper.EmpLogMapper;
import xyz.hw2.pojo.EmpLog;
import xyz.hw2.service.EmpLogService;

/**
 * 员工操作日志服务实现类
 * 实现员工操作日志相关的业务逻辑处理
 */
@Service
public class EmpLogServiceImpl implements EmpLogService {

    @Autowired
    private EmpLogMapper empLogMapper;

    /**
     * 插入员工操作日志记录
     * 使用REQUIRES_NEW传播行为，在一个新的事务中执行日志插入操作
     * 确保日志记录的独立性和可靠性，即使主业务失败日志也能成功记录
     *
     * @param empLog 员工操作日志对象，包含操作时间和操作信息
     */
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)  // 需要在一个新事务中执行
    public void insertLog(EmpLog empLog) {
        empLogMapper.insert(empLog);
    }
}
