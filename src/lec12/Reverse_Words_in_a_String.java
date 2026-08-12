package lec12;

import java.util.Arrays;

public class Reverse_Words_in_a_String { //reverseWords
public static void main(String[] args) {
	String s = "  the   sky is blue";
	 s =s.trim();	
	 String []arr = s.split(" +");
	// System.out.println(Arrays.toString(arr));
	 String ans = "";
	 for(int i = arr.length-1; i >= 0; i--) {
		 ans = ans + arr[i] +" ";
		 
		 
	 }
	 System.out.println(ans); //return ans.trim();	 
  } 
}
/*public class Reverse_Words_in_a_String { //reverseWords
public static void main(String[] args) {
String s = "  the   sky is blue";
 s =s.trim();	
 String []arr = s.split(" +");
// System.out.println(Arrays.toString(arr));
 String ans = "";
 for(int i = arr.length-1; i >= 0; i--) {
	 ans = ans + arr[i] +" ";
	 
	 
 }
 System.out.println(ans); //return ans.trim();	 
} 
}
*/