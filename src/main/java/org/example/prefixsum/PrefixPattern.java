package org.example.prefixsum;

import java.util.HashMap;
import java.util.Map;

public class PrefixPattern {
    public static void main(String[] args) {
        int [] nums = {1,4,2,5,3};
        System.out.println(sumOdedLengthSubarrays(nums));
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

  private static void leftRightSumDifferences(int [] nums){
    int prefixSum = 0;
    int totalSum = 0;
    int [] answer = new int [nums.length];
    for(int i = 0; i < nums.length; i++){
        totalSum += nums[i];
    }
    for(int i = 0; i < nums.length; i++){
        int leftSum = prefixSum;
        int rightSum = totalSum - leftSum - nums[i];
        answer[i] = Math.abs(leftSum - rightSum);
        prefixSum += nums[i];
    }
    for(int list : answer){
        System.out.print(list + " ");
    }
  }

  private static int sumOdedLengthSubarrays(int [] arr){
    int n = arr.length;
    int totalSum = 0;
    for(int i = 0; i < arr.length; i++){
        int left = i + 1;
        int right = n - i;
        int total = left * right;
        int oddSubArray = (total+1) / 2;
        totalSum += arr[i] * oddSubArray;
    }
    return totalSum;
  }

  private static int subarraySum(int[] nums, int k) {
        int prefixSum = 0;
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i = 0 ; i < nums.length; i++){
            
            prefixSum += nums[i];
            int needed = prefixSum - k;
            if(map.containsKey(needed)){
                count += map.get(needed);
            }
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
        
    }
}
