package leetcode.arrays;
import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
            if(set.contains(num)){
                return true;
            }
            set.add(num);
        }
        return false;
    }
}

//with main :
//carefully run , cuz class name is diff

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] array = new int[n];
//         for(int i =0;i<n ;i++){
//             array[i] = sc.nextInt();
//         }
//         boolean duplicatefound = false;
//         for(int i =0; i<array.length; i++){
//             for(int j =i+1 ; j<array.length; j++){
//                 if(array[i]==array[j]){
//                    duplicatefound = true;
//                    break;
//                 }
//             }
//         }
//         if(duplicatefound){
//             System.out.println("Duplicate found"+ true);
//         }
//         else{
//             System.out.println("Duplicate found"+ false);
//         }
//         sc.close();
//     }
// }
