package module01_Array;

//Problem:
//        [2,8,2,6,3,0,1,6,4]
//sum :  10
//
//Exepected o/p
//[2,8] [6,3,0,1] [6,4]

import java.util.ArrayList;
import java.util.List;

public class Test03_All_Sub_Array_Target_Sum {
        public static List<List<Integer>> findSubarrays(int arr[] ,int target){
            List<List<Integer>> result = new ArrayList<>();
            for(int i=0;i<arr.length;i++){

                int currentSum =0;
                List<Integer> tempList = new ArrayList<>();

                for(int j=i;j<arr.length;j++){
                    currentSum = currentSum + arr[j];
                    tempList.add(arr[j]);

                    if(currentSum == target){
                       result.add(new ArrayList<>(tempList));
                    } else if(currentSum > target){
                        break;
                    }
                }
            }
         return result;

        }
    public static void main(String[] args) {
        int[] arr = {2, 8, 2, 6, 3, 0, 1, 6, 4};
        int targetSum = 10;
        List<List<Integer>> output = findSubarrays(arr, targetSum);

        for (List<Integer> subarray : output) {
            System.out.println(subarray);
        }

    }


}
