package Assignment03;
import java.util.*;
public class Majority_Element {
	//public class main {
	    public static void main (String args[]) {
	      Scanner sc = new Scanner(System.in);

	      int n = sc.nextInt();
	      int[] nums = new int[n];
	        
	          for(int i = 0 ; i<n; i++){
	             nums[i] = sc.nextInt();
	              }
	              int count = 0;
	              int maj = 0;
	              for( int i = 0 ; i<n ; i++){
	                  if(count == 0 ){
	                      maj = nums[i];
	                      count = 1;

	                  
	              }
	              else if (nums[i] == maj){
	                  count++;
	              }
	              else{
	                  count --;
	              }
	          }
	          System.out.println(maj);
	      }
	    }



