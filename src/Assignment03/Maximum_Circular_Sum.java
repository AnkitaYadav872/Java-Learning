package Assignment03;
import java.util.*;

public class Maximum_Circular_Sum {

    public static int kadaneMax(int[] arr) {
        int sum = arr[0];
        int ans = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (sum < 0)
                sum = arr[i];
            else
                sum = sum + arr[i];

            if (sum > ans)
                ans = sum;
        }
        return ans;
    }

    public static int kadaneMin(int[] arr) {
        int sum = arr[0];
        int ans = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (sum > 0)
                sum = arr[i];
            else
                sum = sum + arr[i];

            if (sum < ans)
                ans = sum;
        }
        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int[] arr = new int[n];
            int total = 0;

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                total += arr[i];
            }

            int max = kadaneMax(arr);

            if (max < 0) {
                System.out.println(max);
                continue;
            }

            int min = kadaneMin(arr);
            int circular = total - min;

            System.out.println(Math.max(max, circular));
        }
    }
}