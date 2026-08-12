package Recursion_42_ques;

public class Remove_Zeros_From_Number {

    public static int remove(int n) {

        if (n == 0)
            return 0;

        int digit = n % 10;

        if (digit == 0)
            return remove(n / 10);

        return remove(n / 10) * 10 + digit;
    }

    public static void main(String[] args) {

        System.out.println(remove(1020));
    }
}