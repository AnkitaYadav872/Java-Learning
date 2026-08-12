package Assignment03;

import java.util.Scanner;

public class Help_Ramu {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t--> 0) {
			int c1 = sc.nextInt();
			int c2= sc.nextInt();
			
			int c3= sc.nextInt();
		    int c4= sc.nextInt();
			int n = sc.nextInt();
			int m= sc.nextInt();
		
			
			
			int rickshaw = 0;
			
			
			// rickshaw cost
			
			for(int i = 0; i<n;i++) {
				int rides = sc.nextInt();
				
				rickshaw += Math.min(rides *c1, c2);
			}
			
			
			
			rickshaw = Math.min(rickshaw, c3);
			int cab = 0;
			// cab cost
			
			for(int i =0; i<m; i++) {
				
				int rides  = sc.nextInt();
				
				cab += Math.min(rides *c1 ,  c2);
			}
			
			
			cab = Math.min(cab, c3);
			
			
			
			int ans = Math.min(rickshaw + cab , c4);
			
			System.out.println(ans);
			}
			
			
			
			
		}
	
}
