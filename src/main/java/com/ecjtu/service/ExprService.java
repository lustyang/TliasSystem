package com.ecjtu.service;

import com.ecjtu.pojo.Entity.EmpExpr;

import java.util.List;

public interface ExprService {
    /**
     * 根据员工id查询员工工作经历
     */
    List<EmpExpr> getById(Integer id);
}
