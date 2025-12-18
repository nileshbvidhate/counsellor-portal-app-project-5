package com.nv.counsellor.exception;

public class BadCredentialsException extends RuntimeException {
	private static final long serialVersionUID = -6285983403550964866L;

	public BadCredentialsException(String msg) {
		super(msg);
	}

}
