package xyz.hw2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

/**
 * TliasWebManagementApplication Spring Boot启动类
 * 该类用于启动TliasWebManagement应用程序，作为Spring Boot应用的入口点
 */
@ServletComponentScan
@SpringBootApplication
public class TliasWebManagementApplication {
    /**
     * 应用程序主入口方法
     * 负责启动Spring Boot应用程序，初始化Spring应用上下文
     *
     * @param args 命令行参数数组，用于传递启动时的参数配置
     */
    public static void main(String[] args) {
        SpringApplication.run(TliasWebManagementApplication.class, args);
    }
}

