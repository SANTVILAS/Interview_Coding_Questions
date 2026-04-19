package module01_Array;

//Given an integer array nums, find the subarray with the largest sum, and return its sum.
//
//
//
//Example 1:
//
//Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
//Output: 6
//Explanation: The subarray [4,-1,2,1] has the largest sum 6.
public class Test01_Kadane_Algorithms {


    public static int maxSumSubArray(int arr[]){
        int maxSum = 0;
        int currentSum =0;
        for(int i=0;i<arr.length;i++){

            currentSum = currentSum + arr[i];

            if(currentSum>maxSum){
                     maxSum=currentSum;
            }

            if(currentSum<0){
                currentSum =0;
            }

        }
 return maxSum;
    }

    public static void main(String[] args) {
       int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(maxSumSubArray(arr));;

    }

}
