package xyz.hw2.controller;

import com.aliyun.oss.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import xyz.hw2.pojo.Result;
//import xyz.hw2.tliaswebmanagement.utils.AliyunOSSOperator;


/**
 * 文件上传控制器类
 * 处理文件上传相关的HTTP请求
 */
@Slf4j
@RestController
public class UploadController {
    // 本地文件存储方案（已注释，作为备选方案保留）
    /*
     * 该方法演示了如何将上传的文件保存到服务器本地磁盘
     * 接收额外的表单参数name和age，以及文件对象file
     * 示例请求：POST /upload (multipart/form-data)
     *
     * @param name 用户名
     * @param age 年龄
     * @param file 上传的文件对象
     * @return Result 统一响应结果
     * @throws IOException 文件保存时可能抛出的IO异常
     */
//    @PostMapping("/upload")
//    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
//        log.info("接收参数：{}, {}, {}", name, age, file);
//        // 获取原始文件名
//        String originalFilename = file.getOriginalFilename();
//        // 获取文件后缀（如 .jpg, .png等）
//        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
//        // 生成新的文件名, 使用UUID避免文件名冲突
//        String newFileName = UUID.randomUUID().toString() + extension;
//        // 将文件保存到指定目录
//        file.transferTo(new File("D:/Projects/IJ-Projects/tlias-web-management/images/" + newFileName));
//        // 返回成功结果
//        return Result.success();
//    }

//    // 阿里云对象存储方案（当前使用方案）
//    @Autowired
//    private AliyunOSSOperator aliyunOSSOperator;
//
//    /**
//     * 文件上传接口 - 使用阿里云OSS存储
//     * 接收上传的文件并将其存储到阿里云对象存储服务中
//     * 示例请求：POST /upload (multipart/form-data)
//     *
//     * @param file 上传的文件对象
//     * @return Result 统一响应结果，包含文件在OSS中的访问URL
//     * @throws Exception 文件上传过程中可能抛出的异常
//     */
//    @PostMapping("/upload")
//    public Result upload(MultipartFile file) throws Exception {
//        log.info("文件上传：{}", file.getOriginalFilename());
//        // 调用阿里云OSS操作工具类上传文件
//        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
//        log.info("文件上传OSS：{}", url);
//        // 返回包含文件访问URL的成功结果
//        return Result.success(url);
//    }

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传：{}", file.getOriginalFilename());
        // 调用阿里云OSS操作工具类上传文件
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传OSS：{}", url);
        // 返回包含文件访问URL的成功结果
        return Result.success(url);
    }
}
