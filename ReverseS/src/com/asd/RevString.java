package com.asd;

import java.util.Scanner;

public class RevString {

	public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter String :");
	String S= sc.nextLine();
	String Rev = "";
	//String Rev =sc.nextLine();
		for(int i=S.length()-1;i>=0;i--) {
			Rev += S.charAt(i);
		}
		System.out.println("Revserse String is :"+Rev);
	}

}
