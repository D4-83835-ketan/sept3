package com.tka;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		int num;
		int d;
		int s=0;
		int temp ;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no ");
		num = sc.nextInt();
		temp =num;
		
		while(num>0){
			
			d= num%10; //153%10=3       //15%10=5                 //1%10=1
			s=s+d*d*d; //s=0+27              //s=27+125=152      //s=153
			num=num/10;//153/10=15      //15/10=1                 //1/10=1  
			
			
			
		}
		if(s==temp) {
			
			System.out.println("The no is armstrong");
		}
		else {
			System.out.println("not armstrong");
		}
	

	}

}
