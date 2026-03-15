package com.csg.api.config;

import com.csg.api.response.RespData;
import com.csg.api.support.base.BaseException;
import com.csg.api.support.exception.FailException;
import com.csg.api.support.exception.OauthException;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UnknownAccountException;
import org.apache.shiro.authz.UnauthenticatedException;
import org.apache.shiro.authz.UnauthorizedException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.BindException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.HashSet;
import java.util.Set;

@ControllerAdvice //该注解定义全局异常处理类
@ResponseBody
@Slf4j
public class GlobalExceptionHandler {

	@Value("${auth.enable:false}")
	private boolean enable;

	@Value("${auth.authUrl}")
	private String authUrl;

	@ExceptionHandler(value = Exception.class) //该注解声明异常处理方法
	public RespData<String> exceptionHandler(HttpServletRequest request, Exception e) {
		//对于自定义异常的处理
		if (e instanceof FailException) {
			BaseException ex = (BaseException) e;
			return RespData.fail(ex.getMessage());
		} else if (e instanceof OauthException) {
			return RespData.oauthError(e.getMessage());
		}else if (e instanceof BindException) {
			BindException ex = (BindException) e;
			Set<String> errMsg = new HashSet<>();
			for (ObjectError objectError : ex.getAllErrors()) {
				errMsg.add(objectError.getDefaultMessage());
			}
			return RespData.error(String.join("，", errMsg));
		} else if (e instanceof UnknownAccountException) {
			return RespData.accountError();
		} else if (e instanceof AuthenticationException) {
			return RespData.pwdError();
		} else if (e instanceof UnauthenticatedException) {
			if(!enable){
				return RespData.authError("/login");
			}else{
				return RespData.authError(authUrl);
			}
		} else if (e instanceof UnauthorizedException) {
			return RespData.forbiddenError(e.toString());
		} else {
			log.error("异常", e);
			return RespData.error(e.toString());
		}
	}
}
