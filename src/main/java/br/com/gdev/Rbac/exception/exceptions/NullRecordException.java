package br.com.gdev.Rbac.exception.exceptions;

public class NullRecordException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public NullRecordException(String message) {
		super(message);
	}
	
	public NullRecordException(String message, Throwable err) {
		super(message, err);
	}

}
