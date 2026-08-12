package Assignment03;

import java.util.Scanner;

public class Calculate_The_Sum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		long mod = 1000000007;
		int n =sc.nextInt();
		
		long sum = 0;
		//initial sum'
		
		for(int i = 0; i<n ; i++) {
			sum = (sum +sc.nextLong()) % mod;
			
		}
		int j = sc.nextInt();
		while(j --> 0) {
			sc.nextInt();
			sum = (sum * 2)% mod;
			
			
		}
		System.out.println(sum);
	}

}
