package com.campus.help;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.campus.help.mapper")
public class CampusHelpApplication {
    public static void main(String[] args) {
        SpringApplication.run(CampusHelpApplication.class, args);
    }
}