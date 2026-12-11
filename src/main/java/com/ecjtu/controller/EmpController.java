package com.ecjtu.controller;

import com.ecjtu.pojo.DTO.EmpAddDTO;
import com.ecjtu.pojo.DTO.EmpQueryDTO;
import com.ecjtu.pojo.VO.EmpVO;
import com.ecjtu.pojo.VO.PageResult;
import com.ecjtu.pojo.VO.Result;
import com.ecjtu.service.EmpService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emps")
public class EmpController {
    private final static Logger log = LoggerFactory.getLogger(EmpController.class);

    @Autowired
    private EmpService empService;

    /**
     * 分页查询员工
     */
    @GetMapping("/getEmpPage")
    public Result getEmpPage(@RequestBody EmpQueryDTO empQueryDTO) {
        log.info("分页查询员工: {}", empQueryDTO);

        PageResult<EmpVO> pageResult = empService.getPage(empQueryDTO);

        return Result.success(pageResult);
    }

    /**
     * 添加员工
     */
    @PostMapping
    public Result addEmp(@RequestBody EmpAddDTO empAddDTO) {
        log.info("添加员工: {}", empAddDTO);

        empService.add(empAddDTO);

        return Result.success();
    }

    /**
     * 批量删除员工
     */
    @DeleteMapping
    public Result deleteEmpBatch(@RequestParam List<Integer> ids) {
        log.info("批量删除员工: {}", ids);

        empService.deleteBatch(ids);

        return Result.success();
    }

    /**
     * 查询回显,根据id查询员工
     */
    @GetMapping("/getEmpById")
    public Result getEmpById(Integer id) {
        log.info("根据id查询员工: {}", id);

        EmpVO empVO = empService.getById(id);
        //ExprController 根据id查询员工工作经历

        return Result.success(empVO);
    }

    /**
     * 修改员工
     */
    @PutMapping
    public Result updateEmp(@RequestBody EmpAddDTO empAddDTO) {
        log.info("修改员工: {}", empAddDTO);

        empService.update(empAddDTO);

        return Result.success();
    }

    /**
     * 统计员工职位
     */
    @GetMapping("/countEmpPosition")
    public Result countEmpPosition() {
        log.info("统计员工职位");

        return Result.success(empService.countPosition());
    }
}
