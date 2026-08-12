package Recursion_42_ques;

public class Only_Digits_Check {

    public static boolean check(String str, int index) {

        if (index == str.length()) {
            return true;
        }

        if (!Character.isDigit(str.charAt(index))) {
            return false;
        }

        return check(str, index + 1);
    }

    public static void main(String[] args) {

        String str = "1234";

        System.out.println(check(str, 0));
    }
}