package Recursion_42_ques;

public class Count_Even_Numbers {

    public static int countEven(int arr[], int index) {

        if (index == arr.length) {
            return 0;
        }

        if (arr[index] % 2 == 0) {
            return 1 + countEven(arr, index + 1);
        }

        return countEven(arr, index + 1);
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 4};

        System.out.println(countEven(arr, 0));
    }
}