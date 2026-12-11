package com.ecjtu.service.impl;

import com.ecjtu.mapper.DeptMapper;
import com.ecjtu.pojo.Entity.Dept;
import com.ecjtu.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;

    /**
     * 查询所有部门
     */
    @Override
    public List<Dept> getList() {
        return deptMapper.selectList();
    }

    /**
     * 根据id删除部门
     */
    @Override
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);
    }

    /**
     * 添加部门
     */
    @Override
    public void add(Dept dept) {
        deptMapper.insert(dept);
    }

    /**
     * 根据id查询部门
     */
    @Override
    public Dept getById(Integer id) {
        return deptMapper.selectById(id);
    }

    /**
     * 根据id修改部门
     */
    @Override
    public void updateByIdAndName(Dept dept) {
        deptMapper.updateByIdAndName(dept);
    }
}
