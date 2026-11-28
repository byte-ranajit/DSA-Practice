package org.example.prefixsum;

public class PrefixPattern {
    public static void main(String[] args) {
        int [] nums = {-4,-3,-2,-1,4,3,2};
        System.out.println(higestAltitude(nums));
    }
    private static void RunningSum(int [] nums){
        int [] runningSum = new int [nums.length];
        runningSum[0] = nums[0];
        for(int i = 1; i < nums.length; i++){
            runningSum[i] = nums[i] + runningSum[i - 1];
        }
        for (int list : runningSum){
            System.out.print(list + " ");
        }

    }
    class NumArray {
        int [] result;

        NumArray(int [] nums){
            result = new int[nums.length];
            result[0] = nums[0];
            for(int i = 1; i < nums.length; i++){
                result[i] = nums[i] + result[i - 1];
            }
        }

        int sumRange(int left, int right){
            int leftSum = 0;
            if(left != 0){
                leftSum = result[left - 1];
            }
            return result[right] - result[leftSum];
        }
    }

    private static int pivotIndex(int [] arr){
        int totalSum = 0;
        int prefixSum = 0;

        for (int j : arr) {
            totalSum += j;
        }
        for(int i = 0; i < arr.length ; i++){
            int leftSum = prefixSum;
            int rightSum = totalSum - leftSum - arr[i];
            if(leftSum == rightSum){
                return i;
            }
            prefixSum += arr[i];
        }

        return -1;
    }

  private static int higestAltitude(int [] gain){
        int [] result = new int[gain.length + 1];
        for(int i = 0; i < gain.length; i++){
            result[i + 1] = result[i] + gain[i];
        }
        int max = 0;
        for(int arrList : result){
            if(max < arrList){
                max = arrList;
            }
        }
        return max;
  }
}
