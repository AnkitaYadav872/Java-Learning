package Assignment04;

import java.util.*;

public class Arrays_Spiral_Print_Anticlockwise {

    public static void main(String[] args) {
    	

        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] matrix = new int[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int minr = 0;
        int maxr = r - 1;
        int minc = 0;
        int maxc = c - 1;

        while (minr <= maxr && minc <= maxc) {

            // First Column
            for (int i = minr; i <= maxr; i++) {
                System.out.print(matrix[i][minc] + ", ");
            }
            minc++;

            // Bottom Row
            for (int i = minc; i <= maxc; i++) {
                System.out.print(matrix[maxr][i] + ", ");
            }
            maxr--;

            // Last Column
            if (minc <= maxc) {
                for (int i = maxr; i >= minr; i--) {
                    System.out.print(matrix[i][maxc] + ", ");
                }
                maxc--;
            }

            // Top Row
            if (minr <= maxr) {
                for (int i = maxc; i >= minc; i--) {
                    System.out.print(matrix[minr][i] + ", ");
                }
                minr++;
            }
        }

        System.out.print("END");
    }
}