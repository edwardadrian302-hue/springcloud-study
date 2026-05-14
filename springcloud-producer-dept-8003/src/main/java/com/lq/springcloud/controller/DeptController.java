package com.lq.springcloud.controller;

import com.lq.springcloud.bean.Dept;
import com.lq.springcloud.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DeptController {

    @Autowired
    private DeptService service;

    @GetMapping("/all")
    public List<Dept> deptAll(){
        return service.deptAll();
    }

    @GetMapping("/dept/{id}")
    public Dept queryDeptById(@PathVariable("id") int id){
       return service.queryDeptById(id);
    }
}
