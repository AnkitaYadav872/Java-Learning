package Recursion_42_ques;

public class Decimal_To_Binary {

    public static void binary(int n) {

        if (n == 0)
            return;

        binary(n / 2);

        System.out.print(n % 2);
    }

    public static void main(String[] args) {

        binary(5);
    }
}