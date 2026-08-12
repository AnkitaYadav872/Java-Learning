package Recursion_42_ques;

public class First_Occurrence_In_Array {

    public static int first(int arr[], int index, int key) {

        if (index == arr.length) {
            return -1;
        }

        if (arr[index] == key) {
            return index;
        }

        return first(arr, index + 1, key);
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 2};

        System.out.println(first(arr, 0, 2));
    }
}