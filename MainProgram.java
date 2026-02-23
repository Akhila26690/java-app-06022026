package com.codegnan.javaapp06022026.program;
	import com.codegnan.javaapp06022026.custom.InsufficentBalanceExceptionexception;
	import com.codegnan.javaapp06022026.banking.BankOperations;
	public class MainProgram{
		public static void main(String[] args){
		System.out.println("Main Started");
		try{
		BankingOperation bankingOperation = new BankingOperation;
		bankingOperation.withdraw( 10000 , 5000);
		System.out.println("Transaction is Successful ");
		}
		catch (InsufficentBalanceException insufficentBalanceException)
		{
		System.out.println(getMessage());
		}
	}