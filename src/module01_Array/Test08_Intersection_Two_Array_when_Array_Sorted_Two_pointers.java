package module01_Array;

import java.util.ArrayList;
import java.util.List;

public class Test08_Intersection_Two_Array_when_Array_Sorted_Two_pointers {


    public static List<Integer> intersection(int[] arr1,int[] arr2){

        //
        int i=0;
        int j=0;

        List<Integer> list = new ArrayList<>();




        while(i< arr1.length && j<arr2.length){

            if(arr1[i]==arr2[j]){
            list.add(arr1[i]);
                i++;
                j++;
            }else if(arr1[i]<arr2[j]){
                i++;
            }else{
                j++;
            }

        }
        return list;
    }

    static void main() {

        int[] arr1 = {1, 2, 2, 3, 4, 5};
        int[] arr2 = {2, 2, 3, 5, 6};

        System.out.println(intersection(arr1, arr2));

    }
}
