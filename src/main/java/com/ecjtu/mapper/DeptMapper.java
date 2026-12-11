package com.ecjtu.mapper;

import com.ecjtu.pojo.Entity.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    /**
     * 查询所有部门
     */
    @Select("select * from dept order by update_time desc")
    List<Dept> selectList();

    /**
     * 根据id删除部门
     */
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    /**
     * 添加部门
     */
    @Insert("insert into dept (name, create_time, update_time) values (#{name}, now(), now())")
    void insert(Dept dept);

    /**
     * 根据id查询部门
     */
    @Select("select * from dept where id = #{id}")
    Dept selectById(Integer id);

    /**
     * 根据id修改部门
     */
    @Update("update dept set name = #{name}, update_time = now() where id = #{id}")
    void updateByIdAndName(Dept dept);
}
