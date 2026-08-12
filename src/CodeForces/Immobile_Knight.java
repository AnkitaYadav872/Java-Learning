package CodeForces;
import java.util.*;

public class Immobile_Knight {
	public static void main(String[] args) {
		
	
	Scanner sc  = new Scanner(System.in);
	int T = sc.nextInt();
	while(T-- > 0) {
		int n = sc.nextInt();
		int m = sc.nextInt();
		int r = n;
		int c = m;
		boolean found = false;
		for(int row = 0; row<n ; row++) {
			for(int col = 0 ; col<m;col++) {
				boolean res = isIsolated(row,col,n,m);
				if(res == true) {
					found = true;
					r = row+1;
					c = col+1;
					break;
				}
			}
			if(found == true) break;
		}
		System.out.println(r + " " + c);}
	int n = 3;
	int m = 5;
	
	for(int row = 0 ; row <n ; row++) {
		for(int col = 0 ; col< m ; col++) {
			boolean res = isIsolated(row, col, n ,m);
			
			if(res == true) {
				
				System.out.println((row+1) + " "+ (col +1));
				return;
				
		    	}
	    	}	
		}
	System.out.println(n + " " + m);
	}
	public static boolean isIsolated(int row, int col, int n, int m) {
		// TODO Auto-generated method stub
		
	boolean first = ( row -2>= 0 && col -1 >= 0);
	boolean second = (row -2 >= 0 && col + 1 < m);
	boolean third = ( row-1>= 0 && col-2 >= 0);
	boolean fourth = ( row - 1 >= 0 && col+2 < m);
	boolean fifth = (row+1 <n && col-2 >= 0 );
	boolean sixth = ( row + 1 < n && col+2 <   m);
	boolean seventh = ( row +2<n && col-1 > 0);
	boolean eighth = ( row +2 < n && col+1 <m);
	
	
	boolean res = first||second||third||fourth||fifth||sixth||seventh||eighth;
	if(res == true) {
	return false;
	
	}
	
	return true;
	
	
	
  }

}
	                                                                                                                            
	



