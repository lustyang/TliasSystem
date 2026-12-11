package com.ecjtu.controller;

import com.ecjtu.pojo.Entity.EmpExpr;
import com.ecjtu.pojo.VO.Result;
import com.ecjtu.service.ExprService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/expers")
public class ExprController {
    private final static Logger log = LoggerFactory.getLogger(ExprController.class);

    @Autowired
    private ExprService exprService;

    /**
     * 查询回显,根据员工id查询员工工作经历
     */
    @GetMapping
    public Result getExperById(Integer id) {
        log.info("getExperById: {}", id);

        List<EmpExpr> empExprList = exprService.getById(id);

        return Result.success();
    }
}
