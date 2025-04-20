package com.itzhihao.luojun;


import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Slf4j
@ServletComponentScan
@SpringBootApplication
@EnableTransactionManagement
public class LuojunApplication {
    public static void main(String[] args) {
        SpringApplication.run(LuojunApplication.class, args);
        log.info("项目启动成功!!!");
    }
}
