package com.lq.springcloud.controller;

import com.lq.springcloud.bean.Dept;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
public class DeptConsumerController {

    @Autowired
    private RestTemplate restTemplate;

    public static final String SERVER_NAME = "http://server-dept";

    @GetMapping("/con/all")
    public List<Dept> deptList() {
        //采用url的方式进行服务调用
        //return  restTemplate.getForObject("http://localhost:8001/all",List.class);
        //采用服务名的方式，进行服务间的调用
        return restTemplate.getForObject(SERVER_NAME + "/all", List.class);
    }

    @GetMapping("/con/{id}")
    public Dept getDeptByID(@PathVariable("id") int id) {
        return restTemplate.getForObject(SERVER_NAME + "/dept/"+id, Dept.class);
    }
}
