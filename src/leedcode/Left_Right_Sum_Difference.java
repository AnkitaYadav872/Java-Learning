package leedcode;
import java.util.Arrays;
public class Left_Right_Sum_Difference {
	// class Solution {
	    public int[] leftRightDifference(int[] nums) {
	        int rightSum = 0;
	        int leftSum = 0;
	// calculate the total right sum
	        for(int  num : nums){
	            rightSum += num ;
	        }
	        //iterate through the array
	        for(int i = 0 ; i<nums.length ; i++) {
	            // get the value at index i
	            int val = nums[i];
	            // update the right sum
	            rightSum -= val;
	            // difference
	            nums[i] =Math.abs(leftSum - rightSum);
	            leftSum += val;
	        }
	        
	        return nums ;
	    }
	    public static void main(String[] args) {
	    	Left_Right_Sum_Difference obj = new Left_Right_Sum_Difference();
	    	int[] nums = {10,4,8,3};
	    	int[] result = obj.leftRightDifference(nums);
	    	System.out.println(Arrays.toString(result));
		}
	}


