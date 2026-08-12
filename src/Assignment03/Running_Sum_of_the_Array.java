package Assignment03;
import java.util.*;
public class Running_Sum_of_the_Array {
	//import java.util.*;
	//public class Main {
	    public static void main (String args[]) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        int[]  arr = new int[n];


	        //input
	        for(int i = 0 ; i<n ; i++)
	        {
	            arr[i] =sc.nextInt();
	        }
	        //running sum 
	  int sum = 0;
	  for(int i = 0; i<n ; i++){
	      sum = sum + arr[i];
	      arr[i] = sum;
	  }
	        //print
	        for(int i = 0 ; i<n ; i++){
	            System.out.print(arr[i] + " ");
	        }

	    }
	}

