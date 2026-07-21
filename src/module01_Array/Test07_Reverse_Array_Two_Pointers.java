package module01_Array;

public class Test07_Reverse_Array_Two_Pointers {

    public static int[] reverseArray(int arr[]){


        int i=0;
        int j=arr.length-1;


        while(i<j){
            int temp= arr[i];;
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;

        }
        return arr;

    }


    static void main() {
        int arr[] = {2,6,7,8,9,4,2};

        int[] arr1=reverseArray(arr);


        for(int elem:arr1) {
            System.out.print(elem+" ");
        }

    }
}
