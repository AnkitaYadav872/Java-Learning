package Lec13;

public class Wrapper_Class {
	public static void main(String[] args) {
		Integer a1 = 10;
		int a = 5;
		System.out.println(a1); //address  chahiye pr  content print ho raha 
		
		System.out.println(a);   
		Long l = 90l;
		long l1 = 90;
		a1 =a; //Auto-boxing
		a =a1; //un-boxing
		Integer c1 = 90;
		Integer c2 = 90;
		Integer c3 = 170;
		Integer c4 = 170;		
		System.out.println(c1==c2);
		System.out.println(c3==c4); // range ki bahar ho toh alag  se banaye    >127 se bda hua toh change krna hai  
		Character ch1 = 'a'; /// kisme kam kr jata hai 
		
		Character ch2 = 'a';
		System.out.println(ch1 == ch2);
		Boolean b1 = false;
		Boolean b2 = false;
		System.out.println(b1 == b2);
	}

}
