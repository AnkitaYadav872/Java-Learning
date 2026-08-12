
package lec11;

public class Transpose_Matrix {
public static void main(String[] args) {
	int[][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
  
   Transpose(arr);

	for(int i =0;i<arr[0].length;i++) {
		
			for(int j = 0; j< arr.length; j++) {
				System.out.print(arr[j][i]+ " ");
				}
			System.out.println();
		}
	}
		
		
		
		 
	public static void Transpose(int[][] arr) {
		for(int i =0; i<arr.length;i++) {
			for(int j=i+1; j <arr[0].length;i++) {
				int temp = arr[i][j];
				arr[i][j] =arr[i][j];
				arr[j][i]= temp;
			}
		}
		
	 }
}
