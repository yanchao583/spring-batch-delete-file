package com.yc.spring.boot.bctch.utils;

import java.util.List;

/**
 * @author yanchao
 */
public class ResultObject<T> extends Result {
    private boolean success = true;

    public static <T> DataResult<T> data(T obj, String desc) {
        return new DataResult(desc, obj);
    }

    public static <T> DataResult<T> data(T obj) {
        return new DataResult("", obj);
    }

    public static Result desc(String desc) {
        return new Result(desc);
    }

    public static <T> DataResult<PageListResultObject<T>> pageListObject(List<T> rows, int pageNum, int count) {
        return new DataResult("", new PageListResultObject(rows, pageNum, count));
    }

    protected ResultObject(String desc) {
        super(desc);
    }
}
