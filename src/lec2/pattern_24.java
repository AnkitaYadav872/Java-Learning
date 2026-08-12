package lec2;

public class pattern_24{
	public static void main(String[] args) {
		int n = 5;
		int row = 1;
		int space = n-1;
		int val=1;
		int star = 1;
		while(row<=n)
		{
			
			//space 
			int j = 1;
			while (j <= space) {
				System.out.print("\t "); //  \t = tab separated 
				j++;

			}
			// star
						int i = 1;
						while (i <= star) {
							System.out.print(val +"\t ");
							val++;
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
