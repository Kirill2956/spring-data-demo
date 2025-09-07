package com.example.springdatabasicdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.example.springdatabasicdemo.domain.entity")
@EnableJpaRepositories(basePackages = "com.example.springdatabasicdemo.infrastructure.repository")
public class SpringDataBasicDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringDataBasicDemoApplication.class, args);
    }
}
