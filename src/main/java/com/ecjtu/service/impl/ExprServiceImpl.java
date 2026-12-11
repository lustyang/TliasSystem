package com.ecjtu.service.impl;

import com.ecjtu.mapper.ExprMapper;
import com.ecjtu.pojo.Entity.EmpExpr;
import com.ecjtu.service.ExprService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExprServiceImpl implements ExprService {
    @Autowired
    private ExprMapper exprMapper;

    /**
     * 根据员工id查询员工工作经历
     */
    @Override
    public List<EmpExpr> getById(Integer id) {
        return exprMapper.selectById(id);
    }
}
