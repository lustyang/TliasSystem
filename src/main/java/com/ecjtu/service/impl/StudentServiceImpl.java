package com.ecjtu.service.impl;

import com.ecjtu.mapper.StudentMapper;
import com.ecjtu.pojo.DTO.StudentQueryDTO;
import com.ecjtu.pojo.Entity.Student;
import com.ecjtu.pojo.VO.PageResult;
import com.ecjtu.service.StudentService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    /**
     * 条件分页查询学员
     */
    @Override
    public PageResult<Student> getPage(StudentQueryDTO student) {
        PageHelper.startPage(student.getPageNum(), student.getPageSize());

        PageInfo<Student> pageInfo = new PageInfo<>(studentMapper.selectPage(student));

        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }

    /**
     * 批量删除学员
     */
    @Override
    public void deleteBatch(List<Integer> ids) {
        studentMapper.deleteBatch(ids);
    }

    /**
     * 添加学员
     */
    @Override
    public void add(Student student) {
        studentMapper.insert(student);
    }

    /**
     * 根据id查询学员
     */
    @Override
    public Student getById(Integer id) {
        return studentMapper.selectById(id);
    }

    /**
     * 修改学员
     */
    @Override
    public void update(Student student) {
        studentMapper.update(student);
    }

    /**
     * 违纪处理
     */
    @Override
    public void updateViolation(Integer id, Integer score) {
        studentMapper.updateViolation(id, score);
    }
}
