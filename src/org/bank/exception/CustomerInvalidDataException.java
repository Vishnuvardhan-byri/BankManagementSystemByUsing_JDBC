package org.bank.exception;

public class CustomerInvalidDataException extends RuntimeException {
	
	public String exceptionMessage;
	
	public CustomerInvalidDataException()
	{
		
	}

	public CustomerInvalidDataException(String exceptionMessage) {
		
		this.exceptionMessage = exceptionMessage;
	}

	public String getExceptionMessage() {
		return exceptionMessage;
	}

	public void setExceptionMessage(String exceptionMessage) {
		this.exceptionMessage = exceptionMessage;
	}

	@Override
	public String toString() {
		return "CustomerInvalidDataException [exceptionMessage=" + exceptionMessage + "]";
	}
	
	
	
	

}
