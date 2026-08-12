package Recursion_42_ques;

public class Count_Words {

    public static int countWords(String str, int index) {

        if (index == str.length()) {
            return 1;
        }

        if (str.charAt(index) == ' ') {
            return 1 + countWords(str, index + 1);
        }

        return countWords(str, index + 1);
    }

    public static void main(String[] args) {

        String str = "I love code";

        System.out.println(countWords(str, 0));
    }
}