package com.example.demo.common;

/**
 * 统一返回结果实体类
 */
public class Result {
    private Integer code;
    private String msg;
    private Object data;

    // 无参构造
    public Result() {}

    // 全参构造
    public Result(Integer code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 成功返回（带数据）
    public static Result success(String msg, Object data) {
        return new Result(200, msg, data);
    }

    // 成功返回（无数据）
    public static Result success(String msg) {
        return new Result(200, msg, null);
    }

    // 失败返回
    public static Result error(Integer code, String msg) {
        return new Result(code, msg, null);
    }

    // getter & setter
    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}