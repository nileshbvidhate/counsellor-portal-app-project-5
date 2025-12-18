package com.nv.counsellor.exception;


public class BadRequestException extends RuntimeException {

    private static final long serialVersionUID = 1147591999006413657L;

	public BadRequestException(String message) {
        super(message);
    }
}