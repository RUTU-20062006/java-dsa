package leetcode.arrays;
//leetcode code

// class Solution {
//     public int[] runningSum(int[] nums) {

//         int sum = nums[0];

//         for(int i = 1; i < nums.length; i++){
//             sum = sum + nums[i];
//             nums[i] = sum;
//         }

//         return nums;
//     }
// }

//with main : 

import java.util.*;

public class Runningsum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }

        int sum = 0;

        for(int i = 0; i < nums.length; i++){
            sum = sum + nums[i];
            nums[i] = sum;
        }

        System.out.println("Running Sum:");
        System.out.println(Arrays.toString(nums));

        sc.close();
    }
}