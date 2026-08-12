package lec08;

public class Maximum_Subarray {
		int ans = Integer.MIN_VALUE;
		public static void main(String[] args) {
			int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
			System.out.println(Subarray(arr));
	}

	public static int Subarray(int[] arr) {
	    int ans = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			int sum = 0;
			for (int j = i; j < arr.length; j++) {
				// int sum = 0;
				// for(int j = ; j<arr.length; j++) {
				sum += arr[j];
				ans = Math.max(ans, sum);
			}
		}
		return ans;
	}
}
