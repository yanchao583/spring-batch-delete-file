package com.yc.spring.boot.bctch.exceptions;

/**
 * @author yanchao
 * @date 2025/11/3 00:47
 */
public class ExceptionDetail<T> {
    private final T detail;
    private final String code;

    public static <T> ExceptionDetail<T> create(T detail, String code) {
        return new ExceptionDetail(detail, code);
    }

    public ExceptionDetail(T detail, String code) {
        this.detail = detail;
        this.code = code;
    }

    public T getDetail() {
        return this.detail;
    }

    public String getCode() {
        return this.code;
    }
}

