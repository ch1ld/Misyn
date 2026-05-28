package com.misyn.chat.common.result;

import lombok.Data;

@Data
public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    // 成功 + 带数据
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    // 成功 + 自定义提示 + 带数据
    public static <T> Result<T> success(String msg, T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg(msg);
        result.setData(data);
        return result;
    }

    public static <T> Result<T> fail(int code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }

    // 参数错误（固定400）
    public static <T> Result<T> badRequest(String msg) {
        return fail(400, msg);
    }

    // 服务器错误（固定500）
    public static <T> Result<T> serverError() {
        return fail(500, "服务器繁忙，请稍后再试");
    }
}
