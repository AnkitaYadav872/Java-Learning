 package leedcode;
import java.util.Arrays;
public class Partition_Array_Into_Disjoint_Interval {
	
    public int partitionDisjoint(int[] nums) {
         int[] lmax = new int[nums.length];
         int[] rmin = new int[nums.length];

         int max = Integer.MIN_VALUE;
         for(int i = 0 ; i<nums.length; i++){
            max = Math.max(max, nums[i]);
            lmax[i]= max;
         }
         int min =Integer.MAX_VALUE;
         for(int i = nums.length-1 ; i>= 0 ; i--){
            min = Math.min(min , nums[i]);
            rmin[i]= min ;
         }
         for(int i = 1;i<nums.length; i++){
            if(lmax[i-1] <= rmin[i])
            return i ;
         
         }
         return nums.length;
    }
    public static void main(String[] args) {
    	 Partition_Array_Into_Disjoint_Interval obj =
    	 new Partition_Array_Into_Disjoint_Interval();
    	//Solution obj = new Solution();
    	int[] nums = {5,0,3,8,6};
    	int ans = obj.partitionDisjoint(nums);
    	System.out.println("Partition Size=  " + ans );
	}
}

// leeetcode solution
/*class Solution {
public int partitionDisjoint(int[] nums) {
int maxUntilI = nums[0];
int maxInleftPartition = nums[0];
int partitionId = 0;
for(int i = 1; i <nums.length ; i++){
    maxUntilI = Math.max(maxUntilI,nums[i]);
    if(nums[i]<maxInleftPartition){
        maxInleftPartition = maxUntilI;
        partitionId = i;
    }
}
return partitionId+ 1;
}
}*/