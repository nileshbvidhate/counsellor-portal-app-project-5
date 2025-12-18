package com.nv.counsellor.exception;

public class DuplicateEmailException extends RuntimeException{
	
	private static final long serialVersionUID = -3091592479313229571L;

	public DuplicateEmailException(String msg) {
		super(msg);
	}
}
