package Assignment03;

import java.util.Scanner;

public class Alex_Goes_Shopping {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int [] arr = new int[n];
		for(int i = 0 ; i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int q = sc.nextInt();
		while(q -- > 0) {
			int A = sc.nextInt();
			int k = sc.nextInt();
			int count = 0;
			
			
			for(int i = 0; i<n ; i++) {
				if(A % arr[i] == 0) {
					count++;
					
				}
			}
			if(count >= k) {
				System.out.println("yes");
				
			}
			else {
				System.out.println("no");
			}
		}
		 //Scanner ko band (close) kar do, kyunki ab iski zarurat nahi hai.
	}

}
