package com.csg.auth.utils;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class Result implements Serializable {
    public static Integer SUCCESS =  200;

    public static Integer FAILURE = 500;

    public static Integer PERMISSION_DENIED = 401;

    public static Integer USER_AUTH_UNDEFINED = 9999;  //错误码在10000以上时，前端会跳转error.html

    public static Integer USER_AUTH_ERROR = 403; //被踢出时返回
    private Integer code;
    private String uid;
    private String serialNum;
    private String message;

    public static Result error(String uid,String serialNum,String message){
        return new Result(FAILURE,uid,serialNum,message);
    }
    public static Result error(String message){
        return new Result(FAILURE,null,null,message);
    }
    public static Result success(String uid,String serialNum){
        return new Result(SUCCESS,uid,serialNum,"成功");
    }
}
