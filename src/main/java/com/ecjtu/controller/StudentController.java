package com.ecjtu.controller;

import com.ecjtu.pojo.DTO.StudentQueryDTO;
import com.ecjtu.pojo.Entity.Student;
import com.ecjtu.pojo.VO.PageResult;
import com.ecjtu.pojo.VO.Result;
import com.ecjtu.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    /**
     * 条件分页查询学员
     */
    @GetMapping("/getStudentPage")
    public Result getStudentPage(@RequestBody StudentQueryDTO studentQueryDTO) {
        log.info("分页查询学员: {}", studentQueryDTO);

        PageResult<Student> pageResult = studentService.getPage(studentQueryDTO);

        return Result.success(pageResult);
    }

    /**
     * 批量删除员工
     */
    @DeleteMapping
    public Result deleteStudentBatch(@RequestParam List<Integer> ids) {
        log.info("批量删除学员: {}", ids);

        studentService.deleteBatch(ids);

        return Result.success();
    }

    /**
     * 添加学员
     */
    @PostMapping
    public Result addStudent(@RequestBody Student student) {
        log.info("添加学员: {}", student);

        studentService.add(student);

        return Result.success();
    }

    /**
     * 查询回显
     */
    @GetMapping("/{id}")
    public Result getStudentById(@PathVariable Integer id) {
        log.info("根据id查询学员: {}", id);

        Student student = studentService.getById(id);

        return Result.success(student);
    }

    /**
     * 修改学员
     */
    @PutMapping
    public Result updateStudent(@RequestBody Student student) {
        log.info("修改学员: {}", student);

        studentService.update(student);

        return Result.success();
    }

    /**
     * 违纪处理
     */
    @PutMapping("/violation")
    public Result updateStudentViolation(Integer id, Integer score) {
        log.info("违纪处理: {} 违纪分数增加: {}", id, score);

        studentService.updateViolation(id, score);

        return Result.success();
    }
}
