package com.csg.api.response;


public enum RespState {

    Success(200, "成功"), Fail(-1, "失败"), Exception(500, "异常"), Unauthorized(401, "未登录"),
    Forbidden(403,"禁止访问"),PwdErr(-2, "密码错误或用户不存在"), AccountErr(-3, "账号错误"), OauthErr(402, "授权错误");

    private int code;
    private String name;

    RespState(int code, String name) {
        this.code = code;
        this.name = name;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
