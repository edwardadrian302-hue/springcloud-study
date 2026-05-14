package com.lq.springcloud.dao;

import com.lq.springcloud.bean.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface DeptDao {

    List<Dept> deptAll();

    Dept queryDeptById(int id);

    boolean insertDept(Dept dept);
}
