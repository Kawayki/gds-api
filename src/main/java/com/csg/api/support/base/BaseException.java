package com.csg.api.support.base;

public class BaseException extends RuntimeException {

	private Integer code;

	public Integer getCode() {
		return code;
	}

	public BaseException setCode(Integer code) {
		this.code = code;
		return this;
	}

	public BaseException() {
		super();
	}

	public BaseException(String message) {
		super(message);
	}

	public BaseException(String message, Throwable cause) {
		super(message, cause);
	}

	public BaseException(Throwable cause) {
		super(cause);
	}

	protected BaseException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

}
