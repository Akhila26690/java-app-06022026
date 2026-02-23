package com.codegnan.javaapp06022026.customexception;

	public class InsufficentBalanceException extends Exception{
		@Override
		public String getMessage()
	{
		return "Sorry user You Dont Have Enough Balance";
	}
}