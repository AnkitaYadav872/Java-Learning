package Recursion_42_ques;


public class Minimum_Element_In_Array {

    public static int min(int arr[], int index) {

        if (index == arr.length - 1) {
            return arr[index];
        }

        int ans = min(arr, index + 1);

        return Math.min(arr[index], ans);
    }

    public static void main(String[] args) {

        int arr[] = {1, 5, 3};

        System.out.println(min(arr, 0));
    }
}