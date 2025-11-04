package com.yc.spring.boot.bctch.utils;

/**
 * @author yanchao
 */
public class DataResult<T> extends ResultObject<T> {
    private T data;

    protected DataResult(String desc, T data) {
        super(desc);
        this.data = data;
    }

    public T getData() {
        return this.data;
    }
}
