package Recursion_42_ques;

public class Replace_Character {

    public static String replace(String str) {

        if (str.length() == 0) {
            return "";
        }

        char ch = str.charAt(0);

        if (ch == 'a') {
            ch = 'o';
        }

        return ch + replace(str.substring(1));
    }

    public static void main(String[] args) {

        String str = "cat";

        System.out.println(replace(str));
    }
}