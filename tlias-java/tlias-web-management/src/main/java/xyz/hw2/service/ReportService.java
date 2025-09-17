package xyz.hw2.service;

import xyz.hw2.pojo.ClazzCountOption;
import xyz.hw2.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    /**
     * 获取员工职位数据
     */
    JobOption getEmpJobData();

    /**
     * 获取员工性别数据
     */
    List<Map<String, Object>> getEmpGenderData();

    /**
     * 统计学历人数
     */
    List<Map> getStudentDegreeData();

    /**
     * 统计班级人数
     */
    ClazzCountOption getStudentCountData();
}
