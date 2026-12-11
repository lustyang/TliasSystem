package com.ecjtu.pojo.Entity;

import java.time.LocalTime;

public class Dept {
    private Integer id;
    private String name;
    private LocalTime createTime;
    private LocalTime updateTime;

    public Dept() {
    }

    public Dept(Integer id, String name, LocalTime createTime, LocalTime updateTime) {
        this.id = id;
        this.name = name;
        this.createTime = createTime;
        this.updateTime = updateTime;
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
     * @return createTime
     */
    public LocalTime getCreateTime() {
        return createTime;
    }

    /**
     * 设置
     * @param createTime
     */
    public void setCreateTime(LocalTime createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取
     * @return updateTime
     */
    public LocalTime getUpdateTime() {
        return updateTime;
    }

    /**
     * 设置
     * @param updateTime
     */
    public void setUpdateTime(LocalTime updateTime) {
        this.updateTime = updateTime;
    }

    public String toString() {
        return "Dept{id = " + id + ", name = " + name + ", createTime = " + createTime + ", updateTime = " + updateTime + "}";
    }
}
