package com.ecjtu.mapper;

import com.ecjtu.pojo.Entity.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface ExprMapper {
    /**
     * 批量插入员工工作经历
     */
    void insertBatch(List<EmpExpr> empExprList);

    /**
     * 批量删除员工工作经历
     */
    void deleteBatch(List<Integer> ids);

    /**
     * 根据员工id查询员工工作经历
     */
    @Select("select * from emp_expr where emp_id = #{id}")
    List<EmpExpr> selectById(Integer id);
}
