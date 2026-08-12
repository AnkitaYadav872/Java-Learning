package lec16;

public class Board_Path {
	public static void main(String[] args) {
		int n =         4;
		printpath(n, 0 ,"");
		
	}
	public static void printpath(int n , int curr,String ans ) {
		if(curr == n) {
			System.out.println(ans);
			return;
		}
		if(curr>n	) {
			return;
		}
		printpath(n,curr+1,ans+1);	
		printpath(n,curr+2,ans+2);
		printpath(n,curr+3,ans+3);
		
		
	}
	
	

}
