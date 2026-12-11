package com.ecjtu.service.impl;

import com.ecjtu.mapper.ClazzMapper;
import com.ecjtu.mapper.EmpMapper;
import com.ecjtu.pojo.Entity.Clazz;
import com.ecjtu.pojo.VO.EmpVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ecjtu.service.ClazzService;

import java.time.LocalDate;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private EmpMapper empMapper;

    /**
     * 查询班级列表
     */
    @Override
    public List<Clazz> getList() {
        List<Clazz> clazzes = clazzMapper.selectList();
        LocalDate now = LocalDate.now();
        for (Clazz clazz : clazzes) {
            LocalDate beginDate = clazz.getBeginDate();
            LocalDate endDate = clazz.getEndDate();
            //设置班级状态
            if (now.isBefore(beginDate)) {
                clazz.setStatus("未开班");
            } else if (now.isAfter(beginDate) && now.isBefore(endDate)) {
                clazz.setStatus("在读");
            } else {
                clazz.setStatus("已结课");
            }
            //设置班主任姓名
            EmpVO empVO = empMapper.selectById(clazz.getMasterId());
            clazz.setMasterName(empVO.getName());
        }
        return clazzes;
    }

    /**
     * 根据id删除班级
     */
    @Override
    public void deleteById(Integer id) {
        clazzMapper.delete(id);
    }

    /**
     * 添加班级
     */
    @Override
    public void add(Clazz clazz) {
        clazzMapper.insert(clazz);
    }

    /**
     * 根据id查询班级(查询回显)
     */
    @Override
    public Clazz getById(Integer id) {
        Clazz clazz = clazzMapper.selectById(id);
        LocalDate now = LocalDate.now();
        LocalDate beginDate = clazz.getBeginDate();
        LocalDate endDate = clazz.getEndDate();
        //设置班级状态
        if (now.isBefore(beginDate)) {
            clazz.setStatus("未开班");
        } else if (now.isAfter(beginDate) && now.isBefore(endDate)) {
            clazz.setStatus("在读");
        } else {
            clazz.setStatus("已结课");
        }
        //设置班主任姓名
        EmpVO empVO = empMapper.selectById(clazz.getMasterId());
        clazz.setMasterName(empVO.getName());
        return clazz;
    }

    /**
     * 根据id修改班级
     */
    @Override
    public void updateById(Clazz clazz) {
        clazzMapper.updateById(clazz);
    }
}
