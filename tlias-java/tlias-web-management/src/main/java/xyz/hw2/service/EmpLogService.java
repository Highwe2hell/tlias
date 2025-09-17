package xyz.hw2.service;

import xyz.hw2.pojo.EmpLog;

/**
 * 员工操作日志服务接口
 * 定义员工操作日志相关的业务逻辑方法
 */
public interface EmpLogService {

    /**
     * 插入员工操作日志记录
     *
     * @param empLog 员工操作日志对象，包含操作时间和操作信息
     */
    public void insertLog(EmpLog empLog);

}
