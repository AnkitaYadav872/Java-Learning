package Lec19;

public class Leetcode_136_SingleNumber {

	public static int  SingleNumber(int[] nums) {
		 int xor  = 0;
		 for(int i = 0 ; i<nums.length;i++) {
			 xor = xor^ nums[i];
			 
			 
			 
		 }
		 return xor;
		 
		 
		 
	}
}
