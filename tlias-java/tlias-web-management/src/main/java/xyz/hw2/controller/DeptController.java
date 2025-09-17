package xyz.hw2.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import xyz.hw2.pojo.Dept;
import xyz.hw2.pojo.Result;
import xyz.hw2.service.DeptService;

import java.util.List;

/**
 * 部门控制器类
 * 处理部门相关的HTTP请求
 */
@Slf4j // 创建日志对象
@RestController // 表示返回JSON数据
@RequestMapping("/depts") // 请求路径
public class DeptController {
    // 创建日志对象
    // private static final Logger log= LoggerFactory.getLogger(DeptController.class);

    @Autowired // 自动注入
    private DeptService deptService;

    /**
     * 查询所有部门信息
     *
     * @return Result 包含部门列表的统一响应结果
     */
    // @GetMapping("/depts")
    // @RequestMapping(value = "/depts", method = RequestMethod.GET)
    @GetMapping
    public Result list() {
        // System.out.println("查询全部部门数据！");
        log.info("查询全部部门数据！");
        // 调用服务层获取所有部门数据
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

//    /**
//     * 删除部门信息 - 方式一：使用HttpServletRequest获取参数
//     * 该方法通过原始的Servlet API获取请求参数，灵活性较高但代码较繁琐
//     * 示例请求：DELETE /depts?id=1
//     */
//    @DeleteMapping("/depts")
//    public Result delete(HttpServletRequest request) {
//        String idStr = request.getParameter("id");
//        int id = Integer.parseInt(idStr);
//        System.out.println("根据ID删除部门：" + id);
//        return Result.success();
//    }

//    /**
//     * 删除部门信息 - 方式二：使用@RequestParam注解获取参数
//     * 使用注解简化参数获取过程，value指定参数名，required=false表示参数非必需
//     * 注意事项：一旦声明了@RequestParam注解，该参数在请求时必须传递，除非设置required=false
//     * 示例请求：DELETE /depts?id=1
//     */
//    @DeleteMapping("/depts")
//    public Result delete(@RequestParam(value = "id", required = false) Integer deptId) {
//        System.out.println("根据ID删除部门：" + deptId);
//        return Result.success();
//    }

    /**
     * 删除部门信息 - 方式三：省略@RequestParam注解（前端传参时，参数名必须与方法参数名一致）
     * 使用Spring MVC自动绑定机制，将请求参数自动映射到方法参数
     * 注意事项：一旦声明了@RequestParam注解，该参数在请求时必须传递，否则会报错
     * 示例请求：DELETE /depts?id=1
     */
    @DeleteMapping
    public Result delete(Integer id) {
        // System.out.println("根据ID删除部门：" + id);
        log.info("根据ID删除部门：{}", id);
        deptService.deleteById(id);
        return Result.success();
    }

    /**
     * 新增部门信息
     * 接收前端传递的JSON格式部门对象，通过@RequestBody注解进行反序列化
     * 示例请求体：{"name": "新部门"}
     */
    @PostMapping
    public Result add(@RequestBody Dept dept) {
        // System.out.println("新增部门：" + dept);
        log.info("新增部门：{}", dept);
        deptService.add(dept);
        return Result.success();
    }

//    /**
//     * 根据ID查询部门信息 - 使用@PathVariable显式指定路径变量名
//     * 通过RESTful风格的URL获取部门ID，示例请求：GET /depts/1
//     * @param deptId 路径中的部门ID
//     */
//    @GetMapping("/depts/{id}")
//    public Result getInfo(@PathVariable("id") Integer deptId) {
//        System.out.println("根据ID查询部门：" + deptId);
//        return Result.success();
//    }

    /**
     * 根据ID查询部门信息 - 使用@PathVariable自动匹配路径变量名
     * 通过RESTful风格的URL获取部门ID，示例请求：GET /depts/1
     *
     * @param id 路径中的部门ID
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        // System.out.println("根据ID查询部门：" + id);
        log.info("根据ID查询部门：{}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    /**
     * 修改部门信息
     * 接收前端传递的JSON格式部门对象，通过@RequestBody注解进行反序列化
     * 示例请求体：{"id": 1, "name": "更新后的部门名称"}
     */
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        // System.out.println("修改部门：" + dept);
        log.info("修改部门：{}", dept);
        deptService.update(dept);
        return Result.success();
    }
}
