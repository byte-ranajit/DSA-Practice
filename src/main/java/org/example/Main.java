package org.example;

public class Main {
    public static void main(String[] args) {
        int [] nums = {1,2,3,4,5,6,7};
        rotate(nums,3);
    }


    public static void moveZeroes(int[] nums) {
        
        int n = 0;
        int [] result = new int [nums.length];
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != 0){
               result[n] = nums[i];
                n++;
            }
            
        }

        while(n > nums.length){
            result[n] = 0;
            n++;
        }

        for(int list : result){
            System.out.print(list + " ");
        }
    }

    public static int getSecondLargest(int[] arr) {
        // code here
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            if( largest < arr[i]){
                secondLargest = largest;
                largest = arr[i];
            }else if(arr[i] > secondLargest && arr[i] != largest){
                secondLargest =  arr[i];
            }
        }
        if (secondLargest == Integer.MIN_VALUE) {
            return  -1;
            
        }
        return secondLargest;
    }

    public static void rotate(int [] nums, int k){
        int n = k % nums.length;
        int [] result = new int[nums.length];
        for(int i = n; i < nums.length; i++){
            result[i] = nums[i];
        }
        for(int list : result){
            System.out.print(list + " ");
        }
    }
}