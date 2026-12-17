package org.example.twopointer;


public class TwoPointerPattern {
    public static void main(String[] args) {
        int [] nums = {2,0,1};
        sortColor(nums);
    }

    private static char[] reverseString(char[] str) {
        int low = 0;
        int high = str.length - 1;
        while (low < high) {
            char temp = str[low];
            str[low] = str[high];
            str[high] = temp;
            low++;
            high--;
        }
        return str;
    }

    private static boolean pallindrom(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left <= right) {

            char leftChar = str.charAt(0);
            char rightChar = str.charAt(str.length() - 1);

            if (!Character.isLetterOrDigit(leftChar)) {
                left++;
                continue;
            }
            if (!Character.isLetterOrDigit(rightChar)) {
                right--;
                continue;
            }

            if (Character.toLowerCase(leftChar) != Character.toLowerCase(rightChar)) {
                return false;
            }

            left++;
            rightChar--;

        }
        return true;
    }

    public static void squaresOfAsortedArray(int[] nums) {
        int size = nums.length;
        int left = 0;
        int right = size - 1;
        int n = size - 1;
        int [] result = new int [size];
        while (left < right) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if(leftSquare < rightSquare){
                result[n] = rightSquare;
                right--;
            }else {
                result[n] = leftSquare ;
                left++;
            }
            n--;

        }

        for(int list : result){
            System.out.print(list + " ");
        }
    }

    public static void sortColor(int [] nums){
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        while(mid <= high){
            if(nums[mid] == 0){
                int temp =  nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            }else if(nums[mid] == 1){
                mid++;
            }else{
                int temp =  nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;
                high--;
            }
        }

        for(int list : nums){
            System.out.print(list + " ");
        }
    }
}