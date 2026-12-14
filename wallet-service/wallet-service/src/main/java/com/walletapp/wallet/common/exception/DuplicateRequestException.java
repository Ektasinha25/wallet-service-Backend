package com.walletapp.wallet.common.exception;

public class DuplicateRequestException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
    public DuplicateRequestException(String message) {
        super(message);
    }
}
