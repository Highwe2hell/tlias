package xyz.hw2.service;

import org.springframework.stereotype.Service;
import xyz.hw2.pojo.OperateLogQueryParam;
import xyz.hw2.pojo.OperateLog;
import xyz.hw2.pojo.PageResult;

@Service
public interface OperateLogService {
    PageResult<OperateLog> page(OperateLogQueryParam operateLogQueryParam);
}
