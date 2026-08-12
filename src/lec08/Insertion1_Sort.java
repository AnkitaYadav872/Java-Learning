package lec08;

public class Insertion1_Sort {
	
		public static void main(String[] args) {
		   int[] arr = {8,9,1,7,4,11,2};
		   Sort(arr);
//		   InsertLastElement(arr,arr.length-1);
		   for(int i = 0 ; i < arr.length; i++) {
				System.out.print(arr[i] + " ");
			}
		   
		   }
		public static void Sort(int[] arr) {
			for(int i =1; i<arr.length; i++) {
				InsertLastElement(arr,i);
				
			}
			
		}
		public static void InsertLastElement(int[] arr,int i ) {
			int item = arr[i];
			int j = i-1;
			while(j>=0 && arr[j]>item) {
				arr[j+1] =arr[j];
				arr[j] = item;
				j--;
			}
		  }
		}





