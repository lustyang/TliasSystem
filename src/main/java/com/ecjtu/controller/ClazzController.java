package com.ecjtu.controller;

import com.ecjtu.pojo.Entity.Clazz;
import com.ecjtu.pojo.VO.Result;
import com.ecjtu.service.ClazzService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clazzs")
public class ClazzController {

    private final static Logger log = LoggerFactory.getLogger(ClazzController.class);

    @Autowired
    private ClazzService clazzService;

    /**
     * 班级列表查询
     */
    @GetMapping
    public Result getClazzList(){
        log.info("班级列表查询");

        return Result.success(clazzService.getList());
    }

    /**
     * 根据id删除班级
     */
    @DeleteMapping("/{id}")
    public Result deleteClazzById(@PathVariable Integer id){
        log.info("删除班级，id：{}", id);

        clazzService.deleteById(id);

        return Result.success();
    }

    /**
     * 添加班级
     */
    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz){
        log.info("添加班级，{}", clazz);

        clazzService.add(clazz);

        return Result.success();
    }

    /**
     * 根据id查询班级(查询回显)
     */
    @GetMapping("/{id}")
    public Result getClazzById(@PathVariable Integer id){
        log.info("根据id查询班级，id：{}", id);

        return Result.success(clazzService.getById(id));
    }

    /**
     * 根据id修改班级
     */
    @PutMapping
    public Result updateClazzById(@RequestBody Clazz clazz){
        log.info("根据id修改班级，{}", clazz);

        clazzService.updateById(clazz);

        return Result.success();
    }
}
