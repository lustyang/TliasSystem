package com.ecjtu.mapper;

import com.ecjtu.pojo.Entity.Clazz;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ClazzMapper {

    /**
     * 查询班级列表
     */
    @Select("select * from clazz order by update_time desc")
    List<Clazz> selectList();

    /**
     * 根据id删除班级
     */
    @Delete("delete from clazz where id = #{id}")
    void delete(Integer id);

    /**
     * 添加班级
     */
    @Insert("insert into clazz values (#{id}, #{name}, #{room}, now(), #{endDate}, #{masterId}, #{subject}, now(), now())")
    void insert(Clazz clazz);

    /**
     * 根据id查询班级(查询回显)
     */
    @Select("select * from clazz where id = #{id}")
    Clazz selectById(Integer id);

    /**
     * 根据id修改班级
     */
    void updateById(Clazz clazz);
}
