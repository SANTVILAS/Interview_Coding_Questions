package module01_Array;

public class Test07_Reverse_Array_Method2 {
//better to go with 2 pointers

    static void main() {



        int arr[] = {10,20,30,40,50};
        int n=arr.length;
        //agar single fore loop hai toh ka toh sawal hi nhi uthta
        for(int elem:arr) {
            System.out.print(elem+" ");
        }
        for(int i=0;i<n/2;i++){
            int j=n-1-i;//imp line
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }

        System.out.println();
        for(int elem:arr) {
            System.out.print(elem+" ");
        }
    }
}
