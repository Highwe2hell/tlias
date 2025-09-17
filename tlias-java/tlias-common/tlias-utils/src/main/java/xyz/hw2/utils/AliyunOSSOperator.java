package xyz.hw2.utils;//package xyz.hw2.tliaswebmanagement.utils;
//
//import com.aliyun.oss.*;
//import com.aliyun.oss.common.auth.CredentialsProviderFactory;
//import com.aliyun.oss.common.auth.EnvironmentVariableCredentialsProvider;
//import com.aliyun.oss.common.comm.SignVersion;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.multipart.MultipartFile;
//import xyz.hw2.tliaswebmanagement.pojo.Result;
//
//import java.io.ByteArrayInputStream;
//import java.io.IOException;
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.util.UUID;
//
///**
// * 阿里云对象存储服务(OSS)操作工具类
// * 提供文件上传到阿里云OSS的功能
// */
//@Slf4j
//@Component
//public class AliyunOSSOperator {
////    // 方式一：通过@Value注解获取配置信息（已注释，作为备选方案保留）
////    @Value("${aliyun.oss.endpoint}")
////    private String endpoint;
////    @Value("${aliyun.oss.bucket-name}")
////    private String bucketName;
////    @Value("${aliyun.oss.region}")
////    private String region;
//
//    // 方式二：通过@ConfigurationProperties注解获取配置信息（当前使用方案）
//    @Autowired
//    private AliyunOSSProperties aliyunOSSProperties;
//
//    /**
//     * 上传文件到阿里云OSS
//     *
//     * @param content          文件字节数组
//     * @param originalFilename 原始文件名
//     * @return String 文件在OSS中的访问URL
//     * @throws Exception 上传过程中可能抛出的异常
//     */
//    public String upload(byte[] content, String originalFilename) throws Exception {
//        // 获取阿里云OSS的配置信息
//        String endpoint = aliyunOSSProperties.getEndpoint();
//        String bucketName = aliyunOSSProperties.getBucketName();
//        String region = aliyunOSSProperties.getRegion();
//
//        // 从环境变量中获取访问凭证。运行本代码示例之前，请确保已设置环境变量OSS_ACCESS_KEY_ID和OSS_ACCESS_KEY_SECRET。
//        EnvironmentVariableCredentialsProvider credentialsProvider = CredentialsProviderFactory.newEnvironmentVariableCredentialsProvider();
//
//        // 填写Object完整路径，例如202406/1.png。Object完整路径中不能包含Bucket名称。
//        // 获取当前系统日期的字符串,格式为 yyyy/MM
//        String dir = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM"));
//        // 生成一个新的不重复的文件名
//        String newFileName = UUID.randomUUID() + originalFilename.substring(originalFilename.lastIndexOf("."));
//        String objectName = "tlias/" + dir + "/" + newFileName;
//
//        // 创建OSSClient实例。
//        ClientBuilderConfiguration clientBuilderConfiguration = new ClientBuilderConfiguration();
//        clientBuilderConfiguration.setSignatureVersion(SignVersion.V4);
//        OSS ossClient = OSSClientBuilder.create()
//                .endpoint(endpoint)
//                .credentialsProvider(credentialsProvider)
//                .clientConfiguration(clientBuilderConfiguration)
//                .region(region)
//                .build();
//
//        try {
//            // 上传文件到OSS
//            ossClient.putObject(bucketName, objectName, new ByteArrayInputStream(content));
//        } finally {
//            // 关闭OSSClient，释放资源
//            ossClient.shutdown();
//        }
//        // 构造并返回文件访问URL
//        return endpoint.split("//")[0] + "//" + bucketName + "." + endpoint.split("//")[1] + "/" + objectName;
//    }
//}
