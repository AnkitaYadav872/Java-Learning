package Recursion_42_ques;

public class Maximum_Element_In_Array {

    public static int max(int arr[], int index) {

        if (index == arr.length - 1) {
            return arr[index];
        }

        int ans = max(arr, index + 1);

        return Math.max(arr[index], ans);
    }

    public static void main(String[] args) {

        int arr[] = {1, 5, 3};

        System.out.println(max(arr, 0));
    }
}