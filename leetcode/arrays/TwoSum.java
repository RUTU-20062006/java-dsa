package leetcode.arrays;

class Solution {
    public int[] twoSum(int[] nums, int target) {

        for(int i = 0; i < nums.length; i++){
            for(int j = i + 1; j < nums.length; j++){

                if(nums[i] + nums[j] == target){
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{};
    }
}

//with main : 

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] array = new int[n];
//         for(int i =0; i<n ;i++){
//             array[i]=sc.nextInt();
//         }
//         System.out.println("Enter target : ");
//         int target = sc.nextInt();
//         for(int i =0;i<array.length;i++){
//             for(int j  =i+1 ; j<n ;j++)
//             if(array[i]+array[j]==target){
//                System.out.println("2 indexes r :"+i+"&"+j);
//             }
//         }
//         sc.close();
//     }
// }
