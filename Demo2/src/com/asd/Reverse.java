package com.asd;

import java.util.Scanner;

public class Reverse{
	public static void main(String[] args) {
		
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter String :");
	String S = sc.nextLine();
	
	String Rev= new StringBuilder(S).reverse().toString();
	System.out.println("output :"+Rev);
}}
