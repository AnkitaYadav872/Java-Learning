package Assignment03;
import java.util.Scanner;
public class Product_of_Array_Except_Self {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		
		int[] arr = new int[n ];
		
		for(int i = 0 ; i<n ; i++) {
			arr[i] = sc.nextInt();
}
		int[] output = new int[n];
		
		for(int i = 0; i<n ; i++) {
			int product = 1;
			
			
			for(int j = 0 ; j <n; j++) {
				if( i == j) {
					continue;
				}
				product = product *arr[j];
			}
			output[i] = product;
			
		}
		for(int i =0 ; i<n ; i++) {
			System.out.println(output[i] + " " );
		}
		
	}
}
//O(n)
/*
import java.util.*;
puic class Main {
    public static void main(String args[]) {
//package Assignment03;
//import java.util.Scanner;
//public class Product_of_Array_Except_Self {
	
	//public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
        long[] arr  = new long[n];
		
		
	//	int[] arr = new int[n ];
		
		for(int i = 0 ; i<n ; i++) {
			arr[i] = sc.nextInt();
}
       long[] prefix = new long[n];
       long[] suffix = new long[n];
       long[] output = new long[n];    
       
	//	int[] output = new int[n];
    prefix[0] = 1;

    for(int i = 1; i < n; i++) {
    prefix[i] = prefix[i - 1] * arr[i - 1];
}
        
        suffix[n-1] = 1 ;
        for(int i = n-2 ; i >= 0 ; i--){
            suffix[ i] = suffix[ i +1] * arr[i + 1];
        }
		//	output[i] = product;
        for(int i = 0 ; i<n ; i++){
            output[i] = prefix[i] * suffix[i];
        }
        for(int i = 0 ; i<n ; i++){
            System.out.print(output[i] + " ");

		}
		
	}
}

    */