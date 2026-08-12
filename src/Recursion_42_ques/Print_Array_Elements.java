package Recursion_42_ques;

public class Print_Array_Elements {

    public static void print(int arr[], int index) {

        if (index == arr.length) {
            return;
        }

        System.out.print(arr[index] + " ");

        print(arr, index + 1);
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 3};

        print(arr, 0);
    }
}