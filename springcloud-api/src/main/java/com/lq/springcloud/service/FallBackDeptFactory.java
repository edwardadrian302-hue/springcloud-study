package com.lq.springcloud.service;

import com.lq.springcloud.bean.Dept;
import feign.hystrix.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.List;

/**

 * @Description: Hystrix服务降级 ~
 */
@Component
public class FallBackDeptFactory implements FallbackFactory {
    @Override
    public DeptService create(Throwable throwable) {
        return new DeptService() {
            @Override
            public List<Dept> deptAll() {
                return null;
            }

            @Override
            public Dept queryDeptById(int id) {
                return new Dept().setDeptNo(id).setDeptName("该服务已暂停使用");
            }

            @Override
            public boolean insertDept(Dept dept) {
                return false;
            }
        };
    }
}
