package com.ecjtu.pojo.VO;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class EmpVO {
    private String name;
    private String gender;
    private String job;
    private String salary;
    private String image;
    private LocalDate entryDate;
    private LocalDateTime updateTime;
    private String deptName;


    public EmpVO() {
    }

    public EmpVO(String name, String gender, String job, String salary, String image, LocalDate entryDate, LocalDateTime updateTime, String deptName) {
        this.name = name;
        this.gender = gender;
        this.job = job;
        this.salary = salary;
        this.image = image;
        this.entryDate = entryDate;
        this.updateTime = updateTime;
        this.deptName = deptName;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * 设置
     * @param gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * 获取
     * @return job
     */
    public String getJob() {
        return job;
    }

    /**
     * 设置
     * @param job
     */
    public void setJob(String job) {
        this.job = job;
    }

    /**
     * 获取
     * @return salary
     */
    public String getSalary() {
        return salary;
    }

    /**
     * 设置
     * @param salary
     */
    public void setSalary(String salary) {
        this.salary = salary;
    }

    /**
     * 获取
     * @return image
     */
    public String getImage() {
        return image;
    }

    /**
     * 设置
     * @param image
     */
    public void setImage(String image) {
        this.image = image;
    }

    /**
     * 获取
     * @return entryDate
     */
    public LocalDate getEntryDate() {
        return entryDate;
    }

    /**
     * 设置
     * @param entryDate
     */
    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    /**
     * 获取
     * @return updateTime
     */
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    /**
     * 设置
     * @param updateTime
     */
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    /**
     * 获取
     * @return deptName
     */
    public String getDeptName() {
        return deptName;
    }

    /**
     * 设置
     * @param deptName
     */
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String toString() {
        return "EmpVO{name = " + name + ", gender = " + gender + ", job = " + job + ", salary = " + salary + ", image = " + image + ", entryDate = " + entryDate + ", updateTime = " + updateTime + ", deptName = " + deptName + "}";
    }
}
