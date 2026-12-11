package com.ecjtu.service;

import com.ecjtu.pojo.DTO.EmpAddDTO;
import com.ecjtu.pojo.DTO.EmpQueryDTO;
import com.ecjtu.pojo.Entity.Emp;
import com.ecjtu.pojo.VO.EmpVO;
import com.ecjtu.pojo.VO.LoginInfo;
import com.ecjtu.pojo.VO.PageResult;

import java.util.List;
import java.util.Map;

public interface EmpService {
    /**
     * 分页查询员工
     */
    PageResult<EmpVO> getPage(EmpQueryDTO empQueryDTO);

    /**
     * 添加员工
     */
    void add(EmpAddDTO empAddDTO);

    /**
     * 批量删除员工
     */
    void deleteBatch(List<Integer> ids);

    /**
     * 根据id查询员工
     */
    EmpVO getById(Integer id);

    /**
     * 修改员工
     */
    void update(EmpAddDTO empAddDTO);

    /**
     * 统计员工职位
     */
    List<Map<String,Object>> countPosition();

    /**
     * 登录
     */
    LoginInfo login(Emp emp);
}
