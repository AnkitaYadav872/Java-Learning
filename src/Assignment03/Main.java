package Assignment03;
import java.util.*;

public class Main{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();

            int[] arr1 = new int[n];
            int[] arr2 = new int[m];

            for (int i = 0; i < n; i++) {
                arr1[i] = sc.nextInt();
            }

            for (int i = 0; i < m; i++) {
                arr2[i] = sc.nextInt();
            }

            int i = 0;
            int j = 0;

            long sum1 = 0;
            long sum2 = 0;
            long ans = 0;

            while (i < n && j < m) {

                if (arr1[i] < arr2[j]) {
                    sum1 += arr1[i];
                    i++;
                }

                else if (arr1[i] > arr2[j]) {
                    sum2 += arr2[j];
                    j++;
                }

                else {   // Common element

                    ans += Math.max(sum1, sum2);
                    ans += arr1[i];

                    sum1 = 0;
                    sum2 = 0;

                    i++;
                    j++;
                }
            }

            // Remaining elements of arr1
            while (i < n) {
                sum1 += arr1[i];
                i++;
            }

            // Remaining elements of arr2
            while (j < m) {
                sum2 += arr2[j];
                j++;
            }

            ans += Math.max(sum1, sum2);

            System.out.println(ans);
        }

        sc.close();
    }
}