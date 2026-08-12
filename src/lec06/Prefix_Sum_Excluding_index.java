package lec06;

public class Prefix_Sum_Excluding_index {
	public static void main(String[] args) {
		int[] arr = { 3,5,6,2,4,16,7,8,9};
		
	}
	public static void Prefix_Suffix_Sum(int[] arr) {
		int n = arr.length;
		//prefix sum
		int[] left = new int[n];
		for(int i = 1; i < n; i++) {
			left[i]=left[i-1]+ arr[i];
			
		}
		int[] right = new int[n];
		right[n-1] = arr[n-1];
		for(int i = n-2; i >=0; i--) {
			right[i] = right[i +1] + arr[i];
		}
	}

}
