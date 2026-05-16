package com.example.licai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.licai.mapper")
public class LicaiApplication {
    public static void main(String[] args) {
        SpringApplication.run(LicaiApplication.class, args);
    }
}
