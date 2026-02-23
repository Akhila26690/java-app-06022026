package com.codegnan.javaapp06022026.banking;
 import com.codegnan.javaapp06022026.customexception.InsufficientBalanceException;

public class BankingOperations{
	public double withdraw(double currentBalance , int withdrawlAmount) throws InsufficientBalanceException{
		if(withdrawlAmount > currentBalance){
			InsufficientBalanceException insufficientBalanceException = new  InsufficientBalanceException();
			
			throw insufficientBalanceException;
		}else{
			currentBalance -= withdrawlAmount;
		}
		
			return currentBalance;
		}
	
	public double transfer(double currentBalance , int transferAmount) throws InsufficientBalanceException{
	
		if(currentBalance - transferAmount < 1000){
			throw new InsufficientBalanceException();
		}else{
			currentBalance -= transferAmount;
	}
	
		return currentBalance;
	}
}