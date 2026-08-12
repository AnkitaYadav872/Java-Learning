package lec14;
import java.util.ArrayList;
public class Array_List_Demo3 {
public static void main(String[] args) {
	ArrayList<Integer> ll = new ArrayList<>();
	
	//ll.add(10);
	ll.add(10);//O(1)
	ll.add(20);
	ll.add(30);
	ll.add(40);
    ll.add(1,-9);   //O(N)

	System.out.println(ll);
	int[] arr = new int[5];
	for(int x : ll) {
		System.out.println(x + " ");
	}
	System.out.println();
	for(int x : arr) {
		System.out.println(x + " ");
	}
}
}
