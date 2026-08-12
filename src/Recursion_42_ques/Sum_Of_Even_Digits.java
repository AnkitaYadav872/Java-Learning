package Recursion_42_ques;

public class Sum_Of_Even_Digits {

    public static int sum(int n) {

        if (n == 0)
            return 0;

        int digit = n % 10;

        if (digit % 2 == 0)
            return digit + sum(n / 10);

        return sum(n / 10);
    }

    public static void main(String[] args) {

        System.out.println(sum(1234));
    }
}