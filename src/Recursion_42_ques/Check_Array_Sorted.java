package Recursion_42_ques;

public class Check_Array_Sorted {

    public static boolean sorted(int arr[], int index) {

        if (index == arr.length - 1) {
            return true;
        }

        if (arr[index] > arr[index + 1]) {
            return false;
        }

        return sorted(arr, index + 1);
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 3};

        System.out.println(sorted(arr, 0));
    }
}