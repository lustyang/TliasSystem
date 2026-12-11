package com.ecjtu.pojo.VO;

import java.util.List;

public class PageResult<T> {
    private Long count;
    private List<T> pageList;

    public PageResult() {
    }

    public PageResult(Long count, List<T> pageList) {
        this.count = count;
        this.pageList = pageList;
    }

    /**
     * 获取
     * @return count
     */
    public Long getCount() {
        return count;
    }

    /**
     * 设置
     * @param count
     */
    public void setCount(Long count) {
        this.count = count;
    }

    /**
     * 获取
     * @return pageList
     */
    public List<T> getPageList() {
        return pageList;
    }

    /**
     * 设置
     * @param pageList
     */
    public void setPageList(List<T> pageList) {
        this.pageList = pageList;
    }

    public String toString() {
        return "PageResult{count = " + count + ", pageList = " + pageList + "}";
    }
}
