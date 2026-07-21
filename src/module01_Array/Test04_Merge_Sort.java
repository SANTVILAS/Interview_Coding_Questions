package module01_Array;

import java.util.Arrays;

public class Test04_Merge_Sort {

    public static int[] mergeArrays(int arr1[], int arr2[]) {

        int i = 0;
        int j = 0;
        int k = 0;
        int arr3[] = new int[arr1.length + arr2.length];

        // Merge elements from both arrays until one is exhausted
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                arr3[k] = arr1[i];
                i++;
            } else {
                arr3[k] = arr2[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements from arr1 (if any)
        while (i < arr1.length) {
            arr3[k] = arr1[i];
            i++;
            k++;
        }

        // Copy remaining elements from arr2 (if any)
        while (j < arr2.length) {
            arr3[k] = arr2[j];
            j++;
            k++;
        }

        return arr3;
    }

    static void main() {

        int arr1[] = { 1, 3, 5, 7 };

        int arr2[] = { 2, 4, 6, 8,10 };

        int arr3[] = mergeArrays(arr1, arr2);

        System.out.println("Array after merging - " + Arrays.toString(arr3));

    }


}
