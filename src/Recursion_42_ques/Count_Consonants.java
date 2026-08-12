package Recursion_42_ques;

public class Count_Consonants {

    public static int count(String str, int index) {

        if (index == str.length()) {
            return 0;
        }

        char ch = Character.toLowerCase(str.charAt(index));

        if (Character.isLetter(ch) &&
                ch != 'a' && ch != 'e' && ch != 'i' &&
                ch != 'o' && ch != 'u') {

            return 1 + count(str, index + 1);
        }

        return count(str, index + 1);
    }

    public static void main(String[] args) {

        String str = "code";

        System.out.println(count(str, 0));
    }
}