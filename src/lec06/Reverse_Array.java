package lec06;

public class Reverse_Array {
public static void main(String[] args) {
	int[] arr= {3,5,6,2,4,16,7,8,9};
	for(int i =arr.length-1; i>=0;i--) {
		System.out.print(arr[i] + " ");
	}
}
public static void Reverse(int[] arr) {
   int i =0;
   int j=arr.length-1;
   while(i<j) {
	   int temp = arr[i];
	   arr[j] = temp;
	   i++;
	   j--;
   }
	
 }
}
