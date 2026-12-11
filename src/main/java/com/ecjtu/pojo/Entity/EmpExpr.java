package com.ecjtu.pojo.Entity;

import java.time.LocalDate;

public class EmpExpr {
    private Integer id;
    private Integer empId;
    private LocalDate beginTime;
    private LocalDate endTime;
    private String company;
    private String job;

    public EmpExpr() {
    }

    public EmpExpr(Integer id, Integer empId, LocalDate beginTime, LocalDate endTime, String company, String job) {
        this.id = id;
        this.empId = empId;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.company = company;
        this.job = job;
    }

    /**
     * 获取
     * @return id
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取
     * @return empId
     */
    public Integer getEmpId() {
        return empId;
    }

    /**
     * 设置
     * @param empId
     */
    public void setEmpId(Integer empId) {
        this.empId = empId;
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

    /**
     * 获取
     * @return company
     */
    public String getCompany() {
        return company;
    }

    /**
     * 设置
     * @param company
     */
    public void setCompany(String company) {
        this.company = company;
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

    public String toString() {
        return "EmpExpr{id = " + id + ", empId = " + empId + ", beginTime = " + beginTime + ", endTime = " + endTime + ", company = " + company + ", job = " + job + "}";
    }
}
