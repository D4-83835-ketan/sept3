package com.asd;

import java.util.Scanner;

public class RevNo {

	public static void main(String[] args) {

		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no: ");
		int no= sc.nextInt();
		
		
		int RevN = 0,n;
		int S=0;
		
		
		int temp;
		temp = no;
		
		while (no>0) {
			
			n = no %10;   //321%10 = 1
		    RevN = RevN * 10 + n;    // 1
			no = no /10;  //321/10=32
		}
		
		

	
	if(temp == RevN) {
		System.out.println("String is palindrome");
	}
	else {
		System.out.println("String not palindrome");
	}
}
}