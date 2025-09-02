package com.asd;

import java.util.Scanner;

public class Demoinitials{
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = sc.nextLine();
		String [] p = s.split(" ");
		
		if(p.length>=2) {
		
		String s1 = p[0];
		String s2=p[1];
		String initials = ""+s1.charAt(0)+s2.charAt(0);
		
			System.out.println("Output"+initials);
			
			
		}
	
}
}
