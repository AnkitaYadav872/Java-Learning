package Recursion_42_ques;

public class Remove_Duplicates {

    public static String remove(String str) {

        if (str.length() <= 1) {
            return str;
        }

        if (str.charAt(0) == str.charAt(1)) {
            return remove(str.substring(1));
        }

        return str.charAt(0) + remove(str.substring(1));
    }

    public static void main(String[] args) {

        String str = "aabb";

        System.out.println(remove(str));
    }
}