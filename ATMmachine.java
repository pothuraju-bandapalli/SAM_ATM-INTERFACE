package com;

public interface ATMmachine {
	
	void withdrawing(double amount,int pin);
	
	void deposit(double amount,int pin);
	
	void checkBalance(int pin);

}
