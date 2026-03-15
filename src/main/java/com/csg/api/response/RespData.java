package com.csg.api.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
public class RespData<T> {


	private Integer code;
	private boolean success;
	private RespState state;
	private String msg;
	private T data;


	public RespData(RespState state, String msg, T data) {
		this.state = state;
		this.msg = msg;
		this.data = data;
		this.code = state.getCode();
	}

	public RespData(boolean success, RespState state, String msg, T data) {
		this.success = success;
		this.state = state;
		this.msg = msg;
		this.data = data;
		this.code = state.getCode();
	}





	public static <T> RespData<T> success(T data) {
		return new RespData<>(true, RespState.Success, RespState.Success.getName(), data);
	}



	public static <T> RespData<T> fail(String msg) {
		return new RespData<>(RespState.Fail, msg, null);
	}



	public static <T> RespData<T> fail(T data, String msg) {
		return new RespData<>(RespState.Fail, msg, data);
	}

	public static <T> RespData<T> error() {
		return new RespData<>(RespState.Exception, RespState.Exception.getName(), null);
	}

	public static <T> RespData<T> error(String msg) {
		return new RespData<>(RespState.Exception, msg, null);
	}


	public static <T> RespData<T> pwdError() {
		return new RespData<>(RespState.PwdErr, RespState.PwdErr.getName(), null);
	}

	public static <T> RespData<T> accountError() {
		return new RespData<>(RespState.AccountErr, RespState.AccountErr.getName(), null);
	}

	public static <T> RespData<T> authError() {
		return new RespData<>(RespState.Unauthorized, RespState.Unauthorized.getName(), null);
	}

	public static <String> RespData<String> oauthError(String msg) {
		return new RespData<>(RespState.OauthErr, RespState.OauthErr.getName(), msg);
	}


	public static <String> RespData<String> authError(String msg) {
		return new RespData<>(RespState.Unauthorized, RespState.Unauthorized.getName(), msg);
	}

	public static <T> RespData<T> forbiddenError(T data) {
		return new RespData<>(RespState.Forbidden, RespState.Forbidden.getName(), data);
	}


}
