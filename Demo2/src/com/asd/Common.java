package com.asd;

public class Common {

	public static void main(String[] args) {
		
		String str1 = "Ketan bhide";
		String str2 = "Nitish Bhide";
		String str3 = "govind bhide";
		
		String Common = " ";
		
		for(char c : str1.toCharArray()) {
			
			
	            if (str2.indexOf(c) != -1 && str3.indexOf(c) != -1 && Common.indexOf(c) == -1 && c != ' ') {
	               
				
				Common = Common +c ;
				
			}
			
			
		}
		System.out.println("Common char "+Common);
	}

}
