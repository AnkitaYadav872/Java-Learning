package Assignement_2;

import java.util.Scanner;

public class Chewbacca_and_Number { 
	public static void main(String[] args) {
		
	
	Scanner sc = new Scanner(System.in);
	String num = sc.next();
	String ans = "";
	for(int i = 0;i<num.length();i++) {
			int digit =num.charAt(i)-'0';
			int invert = 9-digit;
			//first digit if 9 then no change 
			if(i==0 && digit ==9) {
				ans  += digit;
				
				
			}
		// if invert karne e digit chota ho raha h 
			else if(invert<digit) {
				ans += invert;
				
				
			}
			else {
				ans += digit;
			}
		}
			System.out.println(ans);
	}

}
