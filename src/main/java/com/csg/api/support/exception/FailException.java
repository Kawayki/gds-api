package com.csg.api.support.exception;

import com.csg.api.support.base.BaseException;

public class FailException extends BaseException {

	public FailException() {
		super();
	}

	public FailException(String message) {
		super(message);
	}

	public FailException(String message, Throwable cause) {
		super(message, cause);
	}

	public FailException(Throwable cause) {
		super(cause);
	}

	protected FailException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}
}
