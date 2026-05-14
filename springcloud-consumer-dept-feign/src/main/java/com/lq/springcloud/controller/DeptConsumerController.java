package com.lq.springcloud.controller;

import com.lq.springcloud.bean.Dept;
import com.lq.springcloud.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DeptConsumerController {

    @Autowired
    private DeptService deptService;

    @GetMapping("/con/all")
    public List<Dept> deptList() {
        return deptService.deptAll();
    }

    @GetMapping("/con/{id}")
    public Dept getDeptByID(@PathVariable("id") int id) {
        return deptService.queryDeptById(id);
    }
}
