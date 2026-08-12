
package lec15;

public class Sum_of_N {
 public static void main(String[] args) {
	int a  = 5;
	System.out.println();
  }
 public static  int sum(int n ) {
	 if(n == 0) {
		 return 0 ;
	 }
	 else {
		 int s = sum(n-1);
		 return n+5;
	 }
 }
 
}
