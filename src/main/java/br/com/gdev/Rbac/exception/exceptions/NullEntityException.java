package br.com.gdev.Rbac.exception.exceptions;

public class NullEntityException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public NullEntityException(String message) {
		super(message);
	}
	
	public NullEntityException(String message, Throwable err) {
		super(message, err);
	}
}
