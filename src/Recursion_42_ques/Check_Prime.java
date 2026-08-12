package Recursion_42_ques;

public class Check_Prime {

    public static boolean isPrime(int n, int i) {

        if (n <= 1)
            return false;

        if (i * i > n)
            return true;

        if (n % i == 0)
            return false;

        return isPrime(n, i + 1);
    }

    public static void main(String[] args) {

        int n = 7;

        System.out.println(isPrime(n, 2));
    }
}