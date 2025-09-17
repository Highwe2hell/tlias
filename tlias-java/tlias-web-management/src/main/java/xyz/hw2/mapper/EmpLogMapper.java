package xyz.hw2.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import xyz.hw2.pojo.EmpLog;

/**
 * 员工操作日志数据访问接口
 * 用于操作员工操作日志表(emp_log)的相关数据
 */
@Mapper
public interface EmpLogMapper {

    /**
     * 插入员工操作日志记录
     * 记录员工相关操作的时间和详细信息
     *
     * @param empLog 员工操作日志对象，包含操作时间和操作信息
     */
    @Insert("insert into emp_log (operate_time, info) values (#{operateTime}, #{info})")
    public void insert(EmpLog empLog);
}
