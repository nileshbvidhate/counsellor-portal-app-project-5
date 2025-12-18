package com.nv.counsellor.exception;

public class ResourceNotFoundException  extends RuntimeException{
	private static final long serialVersionUID = 2471125623027055477L;

	public ResourceNotFoundException(String msg)
	{
		super(msg);
	}
}
