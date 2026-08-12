package Recursion_42_ques;

public class Remove_Character_X {

    public static String removeX(String str) {

        if (str.length() == 0) {
            return "";
        }

        char ch = str.charAt(0);

        if (ch == 'x') {
            return removeX(str.substring(1));
        }

        return ch + removeX(str.substring(1));
    }

    public static void main(String[] args) {

        String str = "xoxo";

        System.out.println(removeX(str));
    }
}