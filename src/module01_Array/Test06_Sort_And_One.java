package module01_Array;

import java.util.Arrays;
// we have count and while wla methos

//we alos have 2 pointers

public class Test06_Sort_And_One {

    static void main() {

        int arr[] = {1,0,0,1,1,1,0,0,0};

        int noOfZero =0;

        for(int i=0;i<arr.length;i++){

            if(arr[i]==0){
                noOfZero++;
            }
        }

        for(int i=0;i<arr.length;i++){

            if(i<noOfZero){
                arr[i]=0;
            }else{
                arr[i]=1;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
