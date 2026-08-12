package Recursion_42_ques;

public class Count_Element_Occurrences {

    public static int count(int arr[], int index, int key) {

        if (index == arr.length) {
            return 0;
        }

        if (arr[index] == key) {
            return 1 + count(arr, index + 1, key);
        }

        return count(arr, index + 1, key);
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 2, 3};

        System.out.println(count(arr, 0, 2));
    }
}