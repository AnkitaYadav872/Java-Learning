package Assignment03;
import java.util.*;
public class Von_Neuman_Love_Binary {
	//import java.util.*;
	//public class Main {
	    public static void main(String args[]) {
	    Scanner sc = new Scanner(System.in);


	    int n = sc.nextInt();


	    while(n --> 0 ){
	        String binary = sc.next();

	        int decimal = 0;

	        for(int i = 0; i<binary.length(); i++){
	            decimal = decimal*2 +(binary.charAt(i)-'0');
	   
	   
	    }
	    System.out.println(decimal);
	    }
	}

}
