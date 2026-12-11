package com.ecjtu.service.impl;

import com.ecjtu.mapper.EmpMapper;
import com.ecjtu.mapper.ExprMapper;
import com.ecjtu.pojo.DTO.EmpAddDTO;
import com.ecjtu.pojo.DTO.EmpQueryDTO;
import com.ecjtu.pojo.Entity.Emp;
import com.ecjtu.pojo.Entity.EmpExpr;
import com.ecjtu.pojo.VO.EmpVO;
import com.ecjtu.pojo.VO.LoginInfo;
import com.ecjtu.pojo.VO.PageResult;
import com.ecjtu.service.EmpService;
import com.ecjtu.utils.JwtUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private ExprMapper exprMapper;

    /**
     * 分页查询员工
     */
    @Override
    public PageResult<EmpVO> getPage(EmpQueryDTO empQueryDTO) {
        PageHelper.startPage(empQueryDTO.getPageNum(), empQueryDTO.getPageSize());

        List<EmpVO> empList = empMapper.selectPage(empQueryDTO);

        PageInfo<EmpVO> page = new PageInfo<>(empList);

        return new PageResult(page.getTotal(), page.getList());
    }

    /**
     * 添加员工
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(EmpAddDTO empAddDTO) {
        empAddDTO.setCreateTime(LocalDateTime.now());
        empAddDTO.setUpdateTime(LocalDateTime.now());

        empMapper.insert(empAddDTO);

        for (EmpExpr empExpr : empAddDTO.getEmpExprList()) {
            // 设置员工主键
            empExpr.setEmpId(empAddDTO.getId());
        }

        exprMapper.insertBatch(empAddDTO.getEmpExprList());
    }

    /**
     * 批量删除员工
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteBatch(List<Integer> ids) {
        empMapper.deleteBatch(ids);
        //删除员工对应的工作经历
        exprMapper.deleteBatch(ids);
    }

    /**
     * 根据id查询员工
     */
    @Override
    public EmpVO getById(Integer id) {
        return empMapper.selectById(id);
    }

    /**
     * 修改员工
     */
    @Override
    public void update(EmpAddDTO empAddDTO) {
        empMapper.update(empAddDTO);
        //删除员工对应的工作经历
        exprMapper.deleteBatch(List.of(empAddDTO.getId()));
        //添加员工对应的工作经历
        exprMapper.insertBatch(empAddDTO.getEmpExprList());
    }

    /**
     * 统计职位数量
     */
    @Override
    public List<Map<String, Object>> countPosition() {
        return empMapper.countPosition();
    }

    /**
     * 登录
     */
    @Override
    public LoginInfo login(Emp emp) {
        LoginInfo loginInfo = empMapper.selectByUsernameAndPassword(emp);
        if (loginInfo != null) {
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", loginInfo.getId());
            claims.put("username", loginInfo.getUsername());
            String token = JwtUtils.generateToken(claims);
            loginInfo.setToken(token);
            return loginInfo;
        }
        return null;
    }
}
