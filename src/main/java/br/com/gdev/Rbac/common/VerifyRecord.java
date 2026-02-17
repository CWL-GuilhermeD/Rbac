package br.com.gdev.Rbac.common;

import br.com.gdev.Rbac.exception.exceptions.NullRecordException;

public class VerifyRecord {
	
	public static void requireNonNullRecord(Object record, String message) {
		if(record == null) throw new NullRecordException(message);
	}
}
