package com.lq.springcloud.service;

import com.lq.springcloud.bean.Dept;
import com.lq.springcloud.dao.DeptDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptServiceImpl implements DeptService{

    @Autowired
    private DeptDao deptDao;

    @Override
    public List<Dept> deptAll() {
        return deptDao.deptAll();
    }

    @Override
    public Dept queryDeptById(int id) {
        return deptDao.queryDeptById(id);
    }


    @Override
    public boolean insertDept(Dept dept) {
        return deptDao.insertDept(dept);
    }
}
