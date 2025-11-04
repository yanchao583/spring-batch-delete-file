package com.yc.spring.boot.bctch.utils;

import java.util.List;

/**
 * @author yanchao
 */

public class PageListResultObject<T> {
    private int currentPage;
    private int count;
    private List<T> rows;

    public PageListResultObject() {
    }

    public PageListResultObject(List<T> rows, int currentPage, int count) {
        this.rows = rows;
        this.currentPage = currentPage;
        this.count = count;
    }

    public List<T> getRows() {
        return this.rows;
    }


    public int getCurrentPage() {
        return this.currentPage;
    }

    public int getCount() {
        return this.count;
    }
}

