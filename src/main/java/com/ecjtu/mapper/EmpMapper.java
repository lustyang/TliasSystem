package com.ecjtu.mapper;

import com.ecjtu.pojo.DTO.EmpAddDTO;
import com.ecjtu.pojo.DTO.EmpQueryDTO;
import com.ecjtu.pojo.Entity.Emp;
import com.ecjtu.pojo.VO.EmpVO;
import com.ecjtu.pojo.VO.LoginInfo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    /**
     * 分页查询
     */
    List<EmpVO> selectPage(EmpQueryDTO empQueryDTO);

    /**
     * 添加员工
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")// 获取插入数据的自增主键,工作经历需要员工主键
    @Insert("insert into emp (username,password,name, gender, job, salary, image, entry_date, dept_id,create_time,update_time) " +
            "values (#{username}, #{password}, #{name}, #{gender}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    void insert(EmpAddDTO empAddDTO);

    /**
     * 批量删除员工
     */
    void deleteBatch(List<Integer> ids);

    /**
     * 根据id查询员工
     */
    @Select("select * from emp where id = #{id}")
    EmpVO selectById(Integer id);

    /**
     * 修改员工
     */
    void update(EmpAddDTO empAddDTO);

    /**
     * 统计职位数量
     */
    List<Map<String, Object>> countPosition();

    /**
     * 根据用户名和密码查询员工
     */
    @Select("select id, username, name from emp where username = #{username} and password = #{password}")
    LoginInfo selectByUsernameAndPassword(Emp emp);
}
