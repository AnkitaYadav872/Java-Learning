package lec4;

public class Binary_to_Decimal {
	public static void main(String[] args) {
		int n = 37
				;
		int mul = 1;
		int sum= 0;
		while(n>0) {
			 int rem = n % 10;
			 sum = sum + rem + mul;
			 n=n/2;
			 mul = mul * 2;
			
		}
		System.out.println(sum);
	}
}


	