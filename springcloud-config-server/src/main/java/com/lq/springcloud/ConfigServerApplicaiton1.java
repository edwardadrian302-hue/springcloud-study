package com.lq.springcloud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConfigServerApplicaiton1 {
    public static void main(String[] args) {
        SpringApplication.run(ConfigServerApplicaiton1.class,args);
    }
}