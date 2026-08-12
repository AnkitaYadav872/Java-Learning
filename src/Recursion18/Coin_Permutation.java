package Recursion18;

class Coin_Permutation {

	public static void main(String[] args) {
		int[] coin = {2,5,3};
		int  amount = 8;
	}
	public static void Permutation(int[] coin , int amount , String ans) {
		for(int i = 0; i<coin.length; i++) {
			if(amount >= coin[i]) {
				Permutation(coin , amount-coin[i] , ans +coin[i]);
			}
		}
	}
}
