package com.lq.springcloud.controller;

import com.lq.springcloud.bean.Dept;
import com.lq.springcloud.service.DeptService;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping("/all")
    public List<Dept> deptAll(){
        return deptService.deptAll();
    }

    @GetMapping("/dept/{id}")
    @HystrixCommand(fallbackMethod = "queryDeptByIdHystrix")
    public Dept queryDeptById(@PathVariable("id") int id){
        Dept dept = deptService.queryDeptById(id);
        System.out.println("走进此处："+id);
        if(dept==null){
            throw new RuntimeException("没有这个部门");
        }
        return dept;
    }


    public Dept queryDeptByIdHystrix(@PathVariable("id")int id){
        return new Dept().setDeptNo(-1).setDeptName("未找到该部门").setDbSource("未知数据源");
    }
}
