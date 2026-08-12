
public class Reversal_Algorithm{
	
	public static void main(String[] args) {
	
		int k =3;
		Rotate(arr, k);
		int[] arr = {1,2,3,4,5,6,7};
        for(int i = 0;i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        
        }
    }
    public static void Rotate(int[] arr , int k){

        int n = arr.length;
        k= k% n ;
        //starting ke n-k element Reverse krna h
        Reverse(arr, 0 ,n-k-1);
        // last ke k element Reverse krna h 
        Reverse(arr, n-k,n-1);
    }
    public static void Reverse(int[], arr, int i , int j) {
    	while(i<j) {
    		int temp = arr[i];
    		arr[i]= arr[j];
    		arr[j]= temp;
    		i++;
    		j--;
    	}
		
	}

}
