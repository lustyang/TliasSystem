package com.ecjtu.mapper;

import com.ecjtu.pojo.DTO.StudentQueryDTO;
import com.ecjtu.pojo.Entity.Student;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface StudentMapper {

    /**
     * 条件分页查询学员
     */
    List<Student> selectPage(StudentQueryDTO studentQueryDTO);

    /**
     * 批量删除学员
     */
    void deleteBatch(List<Integer> ids);

    /**
     * 添加学员
     */
    @Insert("insert into student (name, no, gender, phone, id_card, is_college, address, degree, graduation_date, clazz_id, violation_count, violation_score, create_time, update_time) " +
            "values (#{name}, #{no}, #{gender}, #{phone}, #{idCard}, #{isCollege}, #{address}, #{degree}, #{graduationDate}, #{clazzId}, #{violationCount}, #{violationScore}, now(), now())")
    void insert(Student student);

    /**
     * 根据id查询学员
     */
    @Select("select s.*,c.name from student s left join clazz c on s.clazz_id=c.id where s.id = #{id}")
    Student selectById(Integer id);

    /**
     * 修改学员
     */
    void update(Student student);

    /**
     * 违纪处理
     */
    @Update("update student set violation_count = violation_count + 1, violation_score = violation_score + #{score} where id = #{id}")
    void updateViolation(Integer id, Integer score);
}
