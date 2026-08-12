package Recursion_42_ques;

public class Last_Occurrence_In_Array {

    public static int last(int arr[], int index, int key) {

        if (index == arr.length) {
            return -1;
        }

        int ans = last(arr, index + 1, key);

        if (ans != -1) {
            return ans;
        }

        if (arr[index] == key) {
            return index;
        }

        return -1;
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 2};

        System.out.println(last(arr, 0, 2));
    }
}