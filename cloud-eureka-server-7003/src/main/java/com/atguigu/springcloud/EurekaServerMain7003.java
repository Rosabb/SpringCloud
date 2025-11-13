package com.atguigu.springcloud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer  //这是一个eureka服务端
public class EurekaServerMain7003 {
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerMain7003.class, args);  //.class用的是反射
    }
}
