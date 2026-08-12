package Assignment2;

import java.util.Scanner;

public class Count_Digits {
	

	public static int countDigit(int n, int digit) {
		int count = 0;
		// special case 
		if(n ==0 && digit == 0) {
			return 1;
		}
		while(n>0) {
			int rem = n%10;
			if(rem == digit) {
				count++;
			}
			n = n/10;
		}
		return count;
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int digit = sc.nextInt();
		System.out.println(countDigit(n, digit));
	}

}
