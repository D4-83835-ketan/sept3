package com.pack;

import java.util.Scanner;

public class Primeno{
	
	
	public static  boolean isprime (int num) {
		if(num <=1) {
			return false;
			
		}
		
		for (int i=2;i<=Math.sqrt(num);i++) {
			if(num%i==0) {
			return false;
		}
		}
	
	return true;
	}

public static void main(String args[]) {
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter the number");
	int n= sc.nextInt();
	if(isprime(n)) {
		System.out.println("no is prime");
	}
		else {
			System.out.println("no is not prime");
		}
	
	sc.close();
	}

}