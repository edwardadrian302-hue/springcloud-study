package com.lq.springcloud.service;

import com.lq.springcloud.bean.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> deptAll();

    Dept queryDeptById(int id);

    boolean insertDept(Dept dept);
}
