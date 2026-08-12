package lec2;

public class pattern27 {
	public static void main(String[] args) {
		int n = 5;
		int row = 1;
		int space = n-1;
		int star = 1;
		while(row<=n)
		{
			
			//space 
			int j = 1;
			while (j <= space) {
				System.out.print(" ");
				j++;

			}
			// star
                        int val=1;
						int i = 1;
						while (i <= star) {
							System.out.print(val+ " ");
							if(i<star/2+1) {
								val++;}
							else {
								val--;
								}
							
							i++;
						}
			//next 
			System.out.println(" ");
			row++;
			space--;
			star+=2;
		}
	}
	


}
