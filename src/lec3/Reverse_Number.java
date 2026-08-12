package lec3;

public class Reverse_Number {
	public static void main(String[] args) {
		int n = 7858;
		int rev = 0;
		while(n>0) {
			int rem = n%10;
			rev = rev*10+rem; //n*10+rem.0
			n = n/10;
	
		
		}
		System.out.println("Reverse = "+ rev);
		}
	}


 