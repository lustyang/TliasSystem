package com.ecjtu.controller;

import com.ecjtu.pojo.Entity.Dept;
import com.ecjtu.pojo.VO.Result;
import com.ecjtu.service.DeptService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/depts")
public class DeptController {

    private static final Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;

    /**
     * 查询所有部门
     */
    @GetMapping
    public Result listDept(){
        log.info("查询所有部门");

        return Result.success(deptService.getList());
    }

    /**
     * 根据id删除部门
     */
    @DeleteMapping("/{id}")
    public Result deleteDeptById(@PathVariable Integer id){
        log.info("删除部门：{}", id);

        deptService.deleteById(id);

        return Result.success();
    }

    /**
     * 添加部门
     */
    @PostMapping
    public Result addDept(@RequestBody Dept dept){
        log.info("添加部门：{}", dept);

        deptService.add(dept);

        return Result.success();
    }

    /**
     * 根据id查询部门
     */
    @GetMapping("/{id}")
    public Result getDeptById(@PathVariable Integer id){
        log.info("查询部门：{}", id);

        return Result.success(deptService.getById(id));
    }

    /**
     * 根据id修改部门名字
     */
    @PutMapping
    public Result updateDeptByIdAndName(@RequestBody Dept dept){
        log.info("修改部门：{}", dept);

        deptService.updateByIdAndName(dept);

        return Result.success();
    }
}
