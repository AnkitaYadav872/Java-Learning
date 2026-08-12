package lec3;

public class Sum_of_Digit {
	public static void main(String[] args ) {
		int n=6578;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			sum= sum + digit;
			n = n/10;
		}
		System.out.println("Sum = "+ sum);
	}
	

}
