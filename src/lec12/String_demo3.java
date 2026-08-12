package lec12;
import java.util.*;
public class String_demo3 {
	public static void main(String[] args) {
		System.out.println("Hello" + 10+20 + "Bye");  //o/p Hello1020Bye
		System.out.println("hello" + (20+30) + "Bye"); // o/p Hello50Bye
		System.out.println(20+30 + "Hello" + "Bye"); // o/p 50HelloBye // integer  + string + string 
		String str = "Hello";
		System.out.println(str.length());
		System.out.println(str.charAt(1));
		
		//use input lena ho toh kaisa lege
		Scanner sc = new Scanner(System.in);
	//	String s = sc.next(); // only sentence ko print krna ho toh
		String s = sc.nextLine();//nextLine ka use pure line ki liye hota hai
		System.out.println(s);
		
		
		
	}



}
