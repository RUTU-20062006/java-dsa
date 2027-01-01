// public class arrays {
//     //Arrays is non primitive data type
//     //syntax : type[] arrayname = new type[size];
//     public static void main(String[] args) {
//         int[] marks = new int[2];
//         marks[0] = 97;
//         marks[1] = 98;
//         // System.out.println(marks[0]);
//         // System.out.println(marks[1]);
//         for(int i =0; i<2;i++){
//             System.out.println(marks[i]);
//         }
//     }
// }

//search num x in numbers and print its index value
import java.util.*;
// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter size : ");
//         int size = sc.nextInt();
//         int[] numbers = new int[size];
//         System.out.println("Enter numbers : ");
//         for(int i = 0; i<size; i++){
//             numbers[i]=sc.nextInt();
//         }

//         System.out.println("Enter x value which u want to find in numbers");
//         int x = sc.nextInt();
//         for(int i = 0; i<numbers.length; i++){
//             if(numbers[i]==x){
//                 System.out.println("x found in numbers at index : "+ i);
//             }
//         }
//         sc.close();
//     }
// }

//Practice questions 10
//Q1 - Print all elements: Take n numbers as input and print all array elements.

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter size");
//         int n = sc.nextInt();
//         int[] numbers = new int[n];
//         System.out.println("Enter Numbers : ");
//         for(int i = 0; i<n ; i++){
//             numbers[i] = sc.nextInt();
//         }
//         for(int i = 0; i<numbers.length; i++){
//             System.out.println("Array element "+ i +" : "+ numbers[i]);
//         }
//         sc.close();
//     }
// }

//Q2. Find maximum and minimum: Find the largest and smallest element in an array.

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] array = new int[n];
//         for(int i =0; i< n; i++){
//             array[i]= sc.nextInt();
//         }

//         int max =array[0]; 
//         for(int i=0;i<array.length; i++){  
//             if(array[i]>max){
//                 max = array[i];
//             }
//         }
//         System.out.println("Max num : "+max);

//         int min = array[0];
//         for(int i =0; i<array.length;i++){
//             if(array[i]<min){
//                 min = array[i];
//             }
//         }
//         System.out.println("Min num : "+min);
//         sc.close();
//     }
// }

//Q3. Calculate sum and average: Find the sum and average of all elements.

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] array = new int[n];
//         for(int i =0; i< n ;i++){
//             array[i] = sc.nextInt();
//         }
//         //sum
//         int sum = 0 ;
//         for(int i =0 ; i<array.length; i++){
//             sum = sum + array[i];
//         }
//         System.out.println("Sum : "+sum);
//         //avg
//         double avg = sum / (double)array.length;
//         System.out.println("Avg : "+ avg);
//         sc.close();
//     }
// }

//Q4. Linear search: Search for a number x and print its index. If not found, print Not Found.

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] array = new int[n];
//         for(int i = 0 ; i< n ; i++){
//             array[i] = sc.nextInt();
//         }
//         System.out.println("Enter a num x to search : ");
//         int x = sc.nextInt();
//         boolean found = false;
//         for(int i =0 ; i<array.length; i++){
//             if(array[i]==x){
//                 found = true;
//                 System.out.println("x found at index : " + i);
//             }
//         }
//         if(!found){
//            System.out.println("x Not Found");
//         }
//         sc.close();
//     }
// }

//Q5. Count occurrences: Count how many times a given number appears in an array.

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] array = new int[n];
//         for(int i =0; i< n ;i++){
//             array[i] = sc.nextInt();
//         }
//         System.out.println("Enter a num to find its count : ");
//         int x = sc.nextInt();
//         int count = 0;
//         for(int i = 0; i< array.length; i++){
//             if(array[i]==x){
//                 count++;
//             }
//         }
//         System.out.println("Total count of num x is : "+ count);
//         sc.close();
//     }
// }

//Q6. Reverse an array: Print the array in reverse order without creating another array.

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int size = sc.nextInt();
//         int[] array = new int[size];
//         for(int i  = 0; i< size; i++){
//             array[i]= sc.nextInt();
//         }
//         for(int i=0, j = size-1 ;i<j;i++, j--){
           
//                 int temp = array[i];
//                 array[i] = array[j];
//                 array[j] = temp;
//         }
//         for(int i =0 ; i< size; i++){
//             System.out.println(array[i]);
//         }
//         sc.close();
//     }
// }

//Q7. Check sorted array: Check whether the given array is sorted in ascending order.

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int size = sc.nextInt();
//         int[] array = new int[size];
//         for(int i=0; i<size; i++){
//             array[i]= sc.nextInt();
//         }
//         boolean isSorted = true;
//         for(int i=0; i<array.length-1; i++){
//             if(array[i]>array[i+1]){
//                 isSorted = false;
//             }
//         }
//         if(isSorted){
//             System.out.println("Array is sorted");
//         }
//         else{
//             System.out.println("Array is not sorted");
//         }
//     }
// }

//Q8. Find second largest: Find the second-largest distinct element in an array.

// public class arrays{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int size = sc.nextInt();
//         int[] array = new int[size];
//         System.out.println("Enter elemnets: ");
//         for(int i =0 ; i<size; i++){
//             array[i]=sc.nextInt();
//         }
//         int max = array[0];
//         int secmax = Integer.MIN_VALUE;
//         boolean found = false;
//         for(int i =0 ; i< array.length; i++){
//             if(array[i]>max){
//                 secmax = max;
//                 max = array[i];
//                 found = true;
//             }
//             else 
//             {
//                 if(array[i]>secmax && array[i]<max){
//                     secmax=array[i];
//                     found = true;
//                 }
//             }

//         }
//         if(found){
//             System.out.println("Second largest: " + secmax);
//         }
// else{
//     System.out.println("No second largest element exists");
// }
// sc.close();
//     }
// }

//Q9. Two Sum: Given an array and a target, find two different indexes whose values add up to the target.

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


//Q10. Contains Duplicate: Check whether any element appears at least twice.

public class arrays{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];
        for(int i =0;i<n ;i++){
            array[i] = sc.nextInt();
        }
        boolean duplicatefound = false;
        for(int i =0; i<array.length; i++){
            for(int j =i+1 ; j<array.length; j++){
                if(array[i]==array[j]){
                   duplicatefound = true;
                   break;
                }
            }
        }
        if(duplicatefound){
            System.out.println("Duplicate found"+ true);
        }
        else{
            System.out.println("Duplicate found"+ false);
        }
        sc.close();
    }
}