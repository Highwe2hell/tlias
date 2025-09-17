package xyz.hw2.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import xyz.hw2.pojo.Emp;
import xyz.hw2.pojo.EmpQueryParam;
import xyz.hw2.pojo.PageResult;
import xyz.hw2.pojo.Result;
import xyz.hw2.service.EmpService;

import java.util.List;

/**
 * 员工控制器类
 * 处理员工相关的HTTP请求
 */
@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

//    /**
//     * 分页查询员工信息 - 方式一：直接接收查询参数
//     * 通过多个@RequestParam注解分别接收分页和查询条件参数
//     * defaultValue用于设置默认值，避免参数缺失时报错
//     * @DateTimeFormat用于将字符串格式的日期转换为LocalDate对象
//     * 示例请求：GET /emps?page=1&pageSize=10&name=张三&gender=1&begin=2020-01-01&end=2023-12-31
//     * @param page 当前页码，默认为1
//     * @param pageSize 每页显示条数，默认为10
//     * @param name 员工姓名（模糊查询）
//     * @param gender 员工性别（1:男, 2:女）
//     * @param begin 入职日期起始时间
//     * @param end 入职日期结束时间
//     * @return Result 包含分页结果的统一响应
//     */
//    @GetMapping
//    public Result page(@RequestParam(defaultValue = "1") Integer page,
//                       @RequestParam(defaultValue = "10") Integer pageSize,
//                       String name, Integer gender,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
//        log.info("分页查询：{}, {}, {}, {}, {}, {}", page, pageSize, name, gender, begin, end);
//        PageResult<Emp> pageResult = empService.page(page, pageSize, name, gender, begin, end);
//        return Result.success(pageResult);
//    }

    /**
     * 分页查询员工信息 - 方式二：使用封装的查询参数对象
     * 将查询参数封装到EmpQueryParam对象中，提高代码可读性和维护性
     * Spring MVC会自动将请求参数绑定到EmpQueryParam对象的属性上
     * 示例请求：GET /emps?page=1&pageSize=10&name=张三&gender=1&begin=2020-01-01&end=2023-12-31
     *
     * @param empQueryParam 封装的查询参数对象
     * @return Result 包含分页结果的统一响应
     */
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("分页查询：{}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 新增员工信息
     * 接收前端传递的JSON格式员工对象，通过@RequestBody注解进行反序列化
     * 示例请求体：{"name": "张三", "gender": 1, "entryDate": "2023-01-01", ...}
     *
     * @param emp 员工信息对象
     * @return Result 统一响应结果
     */
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("新增员工：{}", emp);
        empService.save(emp);
        return Result.success();
    }

//    /**
//     * 删除员工信息 - 方式一：接收数组参数
//     * 通过@RequestParam接收前端传递的员工ID数组
//     * 示例请求：DELETE /emps?ids=1,2,3
//     * @param ids 要删除的员工ID数组
//     * @return Result 统一响应结果
//     */
//    @DeleteMapping
//    public Result delete(Integer[] ids) {
//        log.info("删除员工：{}", Arrays.toString(ids));
//        return Result.success();
//    }

    /**
     * 删除员工信息 - 方式二：接收List参数
     * 通过@RequestParam接收前端传递的员工ID列表
     * 示例请求：DELETE /emps?ids=1&ids=2&ids=3
     *
     * @param ids 要删除的员工ID列表
     * @return Result 统一响应结果
     */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("删除员工：{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /**
     * 根据ID查询员工信息
     * 通过RESTful风格的URL获取员工ID
     * 示例请求：GET /emps/1
     *
     * @param id 员工ID
     * @return Result 包含员工信息的统一响应结果
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("根据ID查询员工信息：{}", id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    /**
     * 修改员工信息
     * 接收前端传递的JSON格式员工对象，通过@RequestBody注解进行反序列化
     * 示例请求体：{"id": 1, "name": "张三", "gender": 1, "entryDate": "2023-01-01", ...}
     *
     * @param emp 员工信息对象
     * @return Result 统一响应结果
     */
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工信息：{}", emp);
        empService.update(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list() {
        log.info("查询全部员工数据！");
        List<Emp> empList = empService.findAll();
        return Result.success(empList);
    }
}
