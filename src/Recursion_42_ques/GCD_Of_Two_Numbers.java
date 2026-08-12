package Recursion_42_ques;

public class GCD_Of_Two_Numbers {

    public static int gcd(int a, int b) {

        if (b == 0)
            return a;

        return gcd(b, a % b);
    }

    public static void main(String[] args) {

        System.out.println(gcd(12, 18));
    }
}