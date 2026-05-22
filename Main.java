package com;

import java.util.*;
public class Main {
	
	public static void main(String[] args) {
		UserBankAccount user1=new UserBankAccount();
		Scanner sc=new Scanner (System.in);
		user1.setAccountNumber(12345);
		user1.setIFSCcode(745782);
		user1.setUserName("Dhurandhar");
		user1.setBalance(100000);
		user1.setPin(8978);
		System.out.println("Enter pin first Login your account");
		 int pin=sc.nextInt();
		
		System.out.println("=======Welcome to MYBANK=====");
		do {
			System.out.println("How can i help you dear sir /madam");
			System.out.println("1.User Details");
			System.out.println("2.withdraw");
			System.out.println("3.depost the amount");
			System.out.println("4.Check Balance");
			System.out.println("5 Exit");
			
			int choice=sc.nextInt();
			switch (choice) {
			case 1: 
				System.out.println(user1);
			break;
			
			case 2:
				
				System.out.println("Enter Amount& pin");
				
				double amount=sc.nextDouble();
				
				int userPin=sc.nextInt();
				
				user1.withdrawing(amount,userPin );
				break;
				
			case 3:
				System.out.println("Enter amount&Pin");
				
                  double amount1=sc.nextDouble();
				
				int userPin1=sc.nextInt();
				
				user1.deposit(amount1, userPin1);
				
				break;
			case 4:
				System.out.println("Enter pin=");
				
				int pinning=sc.nextInt();
				
				user1.checkBalance(pinning);
				
				break;
			case 5:
			System.out.println("Thank you for using this Bank");
			break;
			
			default:System.out.println("Invaild number");
			}
			if (choice==5) {
				break;
			}
			
		}while(user1.getPin()==pin);
		
	}

}
