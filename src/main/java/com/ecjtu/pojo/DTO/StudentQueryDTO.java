package com.ecjtu.pojo.DTO;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class StudentQueryDTO {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String name;
    private Integer degree;
    private String clazzName;

    public StudentQueryDTO() {
    }

    public StudentQueryDTO(Integer pageNum, Integer pageSize, String name, Integer degree, String clazzName) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.name = name;
        this.degree = degree;
        this.clazzName = clazzName;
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
     * @return degree
     */
    public Integer getDegree() {
        return degree;
    }

    /**
     * 设置
     * @param degree
     */
    public void setDegree(Integer degree) {
        this.degree = degree;
    }

    /**
     * 获取
     * @return clazzName
     */
    public String getClazzName() {
        return clazzName;
    }

    /**
     * 设置
     * @param clazzName
     */
    public void setClazzName(String clazzName) {
        this.clazzName = clazzName;
    }

    public String toString() {
        return "StudentQueryDTO{pageNum = " + pageNum + ", pageSize = " + pageSize + ", name = " + name + ", degree = " + degree + ", clazzName = " + clazzName + "}";
    }
}
