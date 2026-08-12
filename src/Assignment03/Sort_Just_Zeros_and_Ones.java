package Assignment03;

import java.util.Scanner;

public class Sort_Just_Zeros_and_Ones {
 public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int zero = 0;
	
	for(int i = 0;i <n;i++) {
		int x = sc.nextInt();
		
		
		if(x == 0) {
			zero++;
		}
	}
	// print all 0s
	
	for(int i = 0; i<zero; i++) {
		System.out.print( "0 ");
	}
	//all ones 
	for(int i = zero; i< n ; i++  ) {
		System.out.print("1 ");
	}
	sc.close();
}
}
