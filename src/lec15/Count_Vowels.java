package lec15;

public class Count_Vowels {

public static void main(String[] args) {
	String s  =  "coding";
}
public static int countVowels(String s) {
	if(s.length() == 0)
		return 0 ;
	
	
	char ch = s.charAt(0);
	int c = 0; 
	if(ch == 'a'|| ch == 'e'|| ch =='i'|| ch =='o'|| ch == 'u') {
		
	}
	return  c +countVowels(s.substring(1));
	
	
  }
}
