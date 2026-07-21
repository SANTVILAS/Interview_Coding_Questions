package module01_Array;

public class Test05_Second_Highest_Method {

    static void main() {
        int arr[] = { 9, 4, 5, 7, 2, 3 };

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){


            if(arr[i]>largest){
                secondLargest=largest;
                largest=arr[i];
            }

            if(arr[i]>secondLargest && arr[i]!=largest){
                secondLargest=arr[i];
            }

        }
        System.out.println(secondLargest);
    }
}
/*
| Element | Largest | Second Largest |
        | ------: | ------- | -------------- |
        |       9 | 9       | MIN            |
        |       4 | 9       | 4              |
        |       5 | 9       | 5              |
        |       7 | 9       | 7              |
        |       2 | 9       | 7              |
        |       3 | 9       | 7              |
*/
