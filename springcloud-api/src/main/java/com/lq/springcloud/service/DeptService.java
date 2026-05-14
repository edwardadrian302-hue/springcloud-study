package com.lq.springcloud.service;

import com.lq.springcloud.bean.Dept;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "server-dept",fallbackFactory = FallBackDeptFactory.class)
@Component
public interface DeptService {

    @GetMapping("/all")
    List<Dept> deptAll();

    @GetMapping("/dept/{id}")
    Dept queryDeptById(@PathVariable("id") int id);

    @GetMapping("/dept/add")
    boolean insertDept(Dept dept);
}
