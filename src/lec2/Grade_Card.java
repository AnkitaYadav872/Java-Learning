package lec2;

public class Grade_Card {
	public static void main(String[] args) {
		int a = 80;
		if(a>=75) {
			System.out.println( "grade A");
			
			if(a>=65) {
				System.out.println("Grade B");
				
			}
			if(a>=55) {
				System.out.println("grade C");
				
			}
			if(a>=45) {
				System.out.println("grade D");
				
			}
			if(a<45) {
				System.out.println("Fail");
			}
		}
	}

}
