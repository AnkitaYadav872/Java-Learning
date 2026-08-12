package Lec13;

public class StringBuilder_vs_String {
public static void main(String[] args) {
	//StringTC();
	StringBuilderTC();
}
 public static void StringBuilderTC() {
	StringBuilder sb = new StringBuilder();
	for(int i = 0; i <1000_000; i++) {
		sb.append(i);
	}
}
 public static void StringTC() {
	String s = "";
	for(int i = 0; i<1000_000; i++) {
		s = s+i;
	}
  }
}
