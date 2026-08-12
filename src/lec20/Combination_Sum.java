package lec20;

import java.util.ArrayList;

import java.util.*;

public class Combination_Sum {
	public static void main(String[] args) {
		int[] coin = {2,5,3};
		int  amount = 8;
		List<Integer>ll = new ArrayList<>();
		List<List<Integer>> ans = new ArrayList<>();
		Combination(coin , amount ,ll , 0, ans);
	}
	public static void Combination(int[] coin , int amount , List<Integer>ll ,int idx , 	List<List<Integer>>ans) {
		if(amount == 0) {
		//	System.out.println(ll);
			ans.add(new ArrayList<>(ll));
			return ;
		}
		for(int i = 0; i<coin.length; i++) {
			if(amount >= coin[i]) {
				ll.add(coin[i]);
				
				Combination(coin , amount-coin[i] , ll , i , ans);
				ll.remove(ll.size()-1);
				
			}
	
		}
		
		
		
	}



}
