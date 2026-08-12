package lec14;

public class Mininmum_Area_cover_all_ones_leetcode {
	public static void main(String[] args) {
		int[][] grid = {{ 0 ,1 ,0},{1,0,1}};
		System.out.println(Minimum_Area(grid));
	}
   public static int Minimum_Area(int[][] arr) {
	   int minr = Integer.MAX_VALUE;
	   int maxr = Integer.MIN_VALUE;
	   int minc = Integer.MAX_VALUE;
	   int maxc = Integer.MIN_VALUE;
	   for(int i = 0 ; i<arr.length ; i++) {
		   for(int j = 0 ; j<arr[0].length;j++) {
			   if(arr[i][j] == 1) {
				   minr = Math.min(minr,  i);
				   maxr = Math.max(maxr, i);
				   minc = Math.min(minc,  j);
				   maxc = Math.max(maxc, j);
			   }
		   }
	   }
	   return(maxr-minr+1)*(maxc-minc +1);
   }
}
