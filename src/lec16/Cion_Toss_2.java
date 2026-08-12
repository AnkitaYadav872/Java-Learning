package lec16;

public class Cion_Toss_2 {
	public static void main(String[] args) {
		int n = 4;
		Toss(n, "");
	}

	public static void Toss(int n ,String ans) {
		
		if(n == 0) {
			System.out.println(ans);
			return;
		}
		if(ans.charAt(ans.length()-1)!= 'H') {
		Toss(n-1,ans+"H");
		}
		Toss(n-1,ans+"T");
	}
	
}
