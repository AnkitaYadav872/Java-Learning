package Recursion_42_ques;

public class Sum_Of_Array_Elements {

    public static int sum(int arr[], int index) {

        if (index == arr.length) {
            return 0;
        }

        return arr[index] + sum(arr, index + 1);
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 3};

        System.out.println(sum(arr, 0));
    }
}