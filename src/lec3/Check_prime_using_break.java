package lec3;

public class Check_prime_using_break {
	public static void main(String[] args) {
	int n=9;
	int count=0;
	for(int i =2;i<n;i++) {
		if(n%i==0) {
			count++;
			break; // loop se bahar aane ki liye use krna hai
			
		}
	}
	if(count>=1) {
		System.out.println("not prime");
		}
	else {
		System.out.println("prime");
	}
}

}
