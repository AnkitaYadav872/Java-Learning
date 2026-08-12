package lec2;

public class pattern14 {
	public static void main(String[] args) {
		int n = 5;
		int row = 1;
		int space = n-1;
		int star = 1;
		while(row<=2*n-1) {
			int j = 1;
			while (j <= space) {
				System.out.print("  ");
				j++;

			}
			//star
			int i=1;
						while(i<=star) {
				System.out.print("* ");
				i++;
			}
			//mirror
			
			if(row<n) {
			star++;
			space --;
			}
			else {
				star--;
				space++;
			}
				
			//next prep...
			row++;
			System.out.println();
				
			}
		}
}

