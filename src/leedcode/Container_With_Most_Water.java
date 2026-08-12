package leedcode;

public class Container_With_Most_Water {
	public static int maxArea(int[] height) {
		int maxWater = 0;
		int n =   height.length   ;
		for( int i = 0; i< n; i++) {
			for(int j = i+1; j< n ; j ++) {
				int w = j -i;
				int ht = Math.min(height[i],height[j]);
				
				int currWater = w *ht;
				  maxWater =Math.max(maxWater ,currWater);
			}
		}
		return maxWater;
		
	}
	public static void main(String[] args) {
		int[] height = {1,8,6,2,5,4,8,3,7};
		System.out.println(maxArea(height));
	}
	
	

}
