package lec17_Recursion3;

public class lexicographical_number_leetcode386 {
	public static void main(String[] args) {
		int n = 1000;
		Lexicographical (n,0); 
		
		
		
	} 
	public static void  Lexicographical(int n , int curr) {
		if( curr>n) {
			return ;
			
		}
		System.err.println(curr);
		int i = 0;
		if(curr == 0) {
			i = 1;
		}
		for(;i <=9;i++) {
			Lexicographical(n, curr*10 + i);
			
			
			
		}
	}

}
