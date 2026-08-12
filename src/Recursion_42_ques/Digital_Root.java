package Recursion_42_ques;

public class Digital_Root {

    public static int digitSum(int n) {

        if (n == 0)
            return 0;

        return n % 10 + digitSum(n / 10);
    }

    public static int digitalRoot(int n) {

        if (n < 10)
            return n;

        return digitalRoot(digitSum(n));
    }

    public static void main(String[] args) {

        System.out.println(digitalRoot(987));
    }
}