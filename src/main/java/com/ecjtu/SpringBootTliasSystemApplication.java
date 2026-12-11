package com.ecjtu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan//扫描Servlet组件
public class SpringBootTliasSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootTliasSystemApplication.class, args);
    }

}
