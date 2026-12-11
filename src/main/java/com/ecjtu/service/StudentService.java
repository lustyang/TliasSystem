package com.ecjtu.service;

import com.ecjtu.pojo.DTO.StudentQueryDTO;
import com.ecjtu.pojo.Entity.Student;
import com.ecjtu.pojo.VO.PageResult;

import java.util.List;

public interface StudentService {

    /**
     * 条件分页查询学员
     */
    PageResult<Student> getPage(StudentQueryDTO student);

    /**
     * 批量删除学员
     */
    void deleteBatch(List<Integer> ids);

    /**
     * 添加学员
     */
    void add(Student student);

    /**
     * 根据id查询学员
     */
    Student getById(Integer id);

    /**
     * 修改学员
     */
    void update(Student student);

    /**
     * 违纪处理
     */
    void updateViolation(Integer id, Integer score);
}
