package Lec13;

public class Freq_Array2 {
public static void main(String[] args) {
	String s = "asdfghjAasdfg,,,d sdfghrgfbfsrhtuehtdnf";
	 int[] freq = new int[256];
		for(int i = 0 ; i <s.length(); i++) {
			char ch = s.charAt(i);
			freq[ch]++;  // freq[ch -'a] = freq[ch -'a]+1;
			
		}
		for(int i = 0;i<freq.length ; i++) {
			System.out.println(freq[i] + " ");
		}
		
		
		
		
	}
}

