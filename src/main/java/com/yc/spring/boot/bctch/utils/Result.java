package com.yc.spring.boot.bctch.utils;

/**
 * @author yanchao
 */
public class Result {
    private String desc;

    public boolean isSuccess() {
        return true;
    }

    protected Result(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return this.desc;
    }
}
