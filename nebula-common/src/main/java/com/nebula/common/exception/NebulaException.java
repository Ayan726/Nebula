package com.nebula.common.exception;

public class NebulaException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public NebulaException(String msg) {
		super(msg);
	}

	public NebulaException(String message, Throwable cause) {
		super(message, cause);
	}
}
