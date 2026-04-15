package com.example.demo.common;

import java.util.HashMap;
import java.util.Map;

/**
 * 统一返回结果类
 * 所有接口都用这个返回，专业、规范
 */
public class Result {

    // 成功
    public static Map<String, Object> success(Object data) {
        Map<String, Object> res = new HashMap<>();
        res.put("code", 200);
        res.put("msg", "操作成功");
        res.put("data", data);
        return res;
    }

    // 成功（自定义消息）
    public static Map<String, Object> success(String msg, Object data) {
        Map<String, Object> res = new HashMap<>();
        res.put("code", 200);
        res.put("msg", msg);
        res.put("data", data);
        return res;
    }

    // 失败
    public static Map<String, Object> error(int code, String msg) {
        Map<String, Object> res = new HashMap<>();
        res.put("code", code);
        res.put("msg", msg);
        res.put("data", null);
        return res;
    }
}