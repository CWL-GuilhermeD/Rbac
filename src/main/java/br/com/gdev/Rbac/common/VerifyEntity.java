package br.com.gdev.Rbac.common;

import br.com.gdev.Rbac.exception.exceptions.NullEntityException;

public class VerifyEntity {
	
	public static void requireNonNullEntity(Object entity, String message) {
		if (entity == null) throw new NullEntityException(message);
	}
}
