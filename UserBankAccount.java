package com;

import java.util.*;
public class UserBankAccount implements ATMmachine {

	private int IFSCcode;
	
	private String userName;
	
	private int accountNumber;
	
	private int pin;
	
	private double balance;

	

	public int getIFSCcode() {
		return IFSCcode;
	}

	public void setIFSCcode(int iFSCcode) {
		IFSCcode = iFSCcode;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	
	@Override
	public void withdrawing(double amount,int pin) {
		
		if(amount<=balance&&this.pin==pin) {
			balance-=amount;
			System.out.println("WithDraw has done Succesfully");
		}else if(this.pin!=pin){
			System.out.println("Your pin is MisMatch,check the number given");
		}else {
			System.out.println("Bro your account doesnt have that much of amount ,please check the amount first and withdraw amount ");
		}
		
	}

	@Override
	public void deposit(double amount,int pin) {
		
		balance+=amount;
		
		if(this.pin==pin) {
			System.out.println("yourTransction "+amount+" is successfully added to your account");
		}else if(this.pin!=pin) {
			System.out.println("Oh! shit you pin is mismatch try again");
		}else {
			System.out.println("Oh! shit,Transcation is failed");
		}
	}

	@Override
	public void checkBalance(int pin) {
if(this.pin==pin) {

		System.out.println("You Balance is="+getBalance());
}else {
	System.out.println("Bro, pin is wrong bro....Check Again");
}
	}

	@Override
	public String toString() {
		return "UserBankAccount [IFSCcode=" + IFSCcode + ", userVame=" + userName + ", accountNumber=" + accountNumber
				+ "]";
	}
	

}
