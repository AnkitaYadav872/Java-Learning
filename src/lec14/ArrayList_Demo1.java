package lec14;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayList_Demo1 {
	public static void main(String[] args) {
		ArrayList<Integer> ll = new ArrayList<>();
		
		
		ll.add(10);//O(1)
		ll.add(20);
		ll.add(30);
		ll.add(40);
	ll.add(1,-9);   //O(N)
		System.out.println(ll);
		 System.out.println(ll.get(0));
		 System.out.println(ll.remove(1)); //O(N)
		 System.out.println(ll);
		 
		 ll.set(2,-11); // O(1)		 
		 
		 System.out.println(ll); //O(1)
		 Collections.sort(ll); //O(NlogN)
		 Collections.reverse(ll); // O(N)
         System.out.println(ll);	
         for(int i =0; i<ll.size(); i++) {
        	 System.out.print(ll.get(i) + " ");
         }
		
	}
	
	
}
