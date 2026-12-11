package com.ecjtu.service;

import com.ecjtu.pojo.Entity.Clazz;
import java.util.List;

public interface ClazzService {

    /**
     * 查询班级列表
     */
    List<Clazz> getList();

    /**
     * 根据id删除班级
     */
    void deleteById(Integer id);

    /**
     * 添加班级
     */
    void add(Clazz clazz);

    /**
     * 根据id查询班级(查询回显)
     */
    Clazz getById(Integer id);

    /**
     * 根据id修改班级
     */
    void updateById(Clazz clazz);
}
