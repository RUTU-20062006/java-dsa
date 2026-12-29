import java.util.*;
// public class Functions {
//     public static void printMyName(String name){
//         System.out.println(name);
//         return;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String name = sc.next();
//         printMyName(name);
//         sc.close();
//     }
    
// }

// public class Functions {
//     public static int printSum(int a, int b){
//           int sum = a + b;
//           return sum;
//     }
//     public static void main(String[] args) {
//         System.out.println("Enter 2 numbers: ");
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int sum = printSum(a, b);
//         System.out.println("Sum of 2 numbers: " + sum);
//         sc.close();
//     }
// }

// public class Functions{
//     public static int Product(int a, int b){
//       int pro = a * b;
//       return pro;
//     }
// public static void main(String[] args) {
//     System.out.println("Enter 2 numbers for multiplictaion");
//     Scanner sc = new Scanner(System.in);
//     int a = sc.nextInt();
//     int b = sc.nextInt();
//     int multiply = Product(a, b);
//     System.out.println("Product of two numbers: "+ multiply);
//     sc.close();
// }
// }

public class Functions{
    public static void numFactorial(int n){
        int fact = 1;
        for(int i = n; i>=1; i--){
            fact = fact * i;
        }
        System.out.println(fact);
    }
    public static void main(String[] args) {
        System.out.println("Enter a num for factorial !");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        numFactorial(n);
        sc.close();
    }
}