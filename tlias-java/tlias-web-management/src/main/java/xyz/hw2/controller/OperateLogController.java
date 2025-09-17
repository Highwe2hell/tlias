package xyz.hw2.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import xyz.hw2.pojo.OperateLog;
import xyz.hw2.pojo.OperateLogQueryParam;
import xyz.hw2.pojo.PageResult;
import xyz.hw2.pojo.Result;
import xyz.hw2.service.OperateLogService;

@Slf4j
@RestController
@RequestMapping("/log")
public class OperateLogController {
    @Autowired
    private OperateLogService operateLogService;

    @GetMapping("/page")
    public Result page(OperateLogQueryParam operateLogQueryParam) {
        log.info("分页查询：{}", operateLogQueryParam);
        PageResult<OperateLog> pageResult = operateLogService.page(operateLogQueryParam);
        return Result.success(pageResult);
    }
}
