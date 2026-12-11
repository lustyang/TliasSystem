package com.ecjtu.pojo.DTO;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class EmpQueryDTO {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String name;
    private Integer gender;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate beginTime;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;

    public EmpQueryDTO() {
    }

    public EmpQueryDTO(Integer pageNum, Integer pageSize, String name, Integer gender, LocalDate beginTime, LocalDate endTime) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.name = name;
        this.gender = gender;
        this.beginTime = beginTime;
        this.endTime = endTime;
    }

    /**
     * 获取
     * @return pageNum
     */
    public Integer getPageNum() {
        return pageNum;
    }

    /**
     * 设置
     * @param pageNum
     */
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    /**
     * 获取
     * @return pageSize
     */
    public Integer getPageSize() {
        return pageSize;
    }

    /**
     * 设置
     * @param pageSize
     */
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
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
    public Integer getGender() {
        return gender;
    }

    /**
     * 设置
     * @param gender
     */
    public void setGender(Integer gender) {
        this.gender = gender;
    }

    /**
     * 获取
     * @return beginTime
     */
    public LocalDate getBeginTime() {
        return beginTime;
    }

    /**
     * 设置
     * @param beginTime
     */
    public void setBeginTime(LocalDate beginTime) {
        this.beginTime = beginTime;
    }

    /**
     * 获取
     * @return endTime
     */
    public LocalDate getEndTime() {
        return endTime;
    }

    /**
     * 设置
     * @param endTime
     */
    public void setEndTime(LocalDate endTime) {
        this.endTime = endTime;
    }

    public String toString() {
        return "EmpQueryDTO{pageNum = " + pageNum + ", pageSize = " + pageSize + ", name = " + name + ", gender = " + gender + ", beginTime = " + beginTime + ", endTime = " + endTime + "}";
    }
}
