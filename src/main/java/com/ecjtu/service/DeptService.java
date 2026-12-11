package com.ecjtu.service;

import com.ecjtu.pojo.Entity.Dept;

import java.util.List;

public interface DeptService {
    /**
     * 查询所有部门
     */
    List<Dept> getList();

    /**
     * 根据id删除部门
     */
    void deleteById(Integer id);

    /**
     * 添加部门
     */
    void add(Dept dept);

    /**
     * 根据id查询部门
     */
    Dept getById(Integer id);

    /**
     * 根据id修改部门
     */
    void updateByIdAndName(Dept dept);
}
