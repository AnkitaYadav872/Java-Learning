package lec06;

public class Reverse_Array_Range {
	public static void main(String[] args) {
		 int[] arr = {3,5,6,2,4,16,7,8,9};
		 Reverse(arr, 2 ,6);
		 for(int i =0; i< arr.length; i++) {
			 System.out.println(arr[i] + " ");
		 }
				 
		 
 	}
	public static void Reverse(int[] arr, int i, int j) {
		while(i<j) {
			int temp = arr[i];
			arr[i]= arr[j];
			arr[j] = temp;
			i++;
			j--;
		}
		
	
	}
	

}
