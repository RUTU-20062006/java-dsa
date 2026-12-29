import java.util.*;

//avg of 3 nums
// public class exercise {
//     public static double calculateAverage(int a, int b, int c){
//        double avg = (a + b + c)/3.0;
//        return avg;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         double average = calculateAverage(a,b,c);
//         System.out.println("Avg of 3 nums : "+ average);
//         sc.close();
//     }
// }

//sum of all odd numbers from 1 to n
// public class exercise{
//     public static void oddSum(int n){
//         int sum = 0;
//         for(int i = 1; i<=n ; i++){
//             if(i%2!=0){
//                sum = sum + i;
//             }
//         }
//         System.out.println("Sum of odd nums: "+ sum);
//     }
//     public static void main(String[] args) {
//         System.out.println("Enter n value :");
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         oddSum(n);
//         sc.close();
//     }
// }

//takes in 2 numbers and returns the greater of those two
// public class exercise{
//     public static int greaterNum(int a, int b){
//         if(a > b ){
//             return a;
//         }
//         else{
//             return b;
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int greaternum = greaterNum(a, b);
//         System.out.println("Greater number : " + greaternum);
//         sc.close();
//     }
// }

//radius as input and returns the circumference of a circle
// public class exercise{
//     public static double circumCalculate(int r){
//        double circum = 2 * 3.14 * r ;
//         return circum;
//     }
//     public static void main(String[] args) {
//         System.out.print("Enter radius : ");
//         Scanner sc = new Scanner(System.in);
//         int r = sc.nextInt();
//         double circumference = circumCalculate(r);
//         System.out.println("Circumference of a circle: "+circumference);
//         sc.close();
//     }
// }

//age as input and returns whether that person is eligible to vote or not
// public class exercise{
//     public static boolean voteEligiblity(int age){
//         if(age>18){
//             return true;
//         }
//         else{
//             return false;
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int age = sc.nextInt();
//         boolean eligible = voteEligiblity(age);
//         System.out.println("Is the person eligible : "+eligible);
//         sc.close();
//     }
// }

//infinite loop using do while condition
// public class exercise {
//     public static void main(String[] args) {
//         do {
//             System.out.println("Hello Java");
//         } while (true);
//     }
// }

//enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered
// public class exercise{
//     public static void main(String[] args) {
//         System.out.print("How many numbers do u want to enter ? :");
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int positive = 0;
//         int negative = 0;
//         int zeros = 0;
//         for(int j=1; j<=n ; j++){
        
//             System.out.println("Enter num :");
//             int i = sc.nextInt();
//             if(i<0){
//                 System.out.println("Negative number");
//                 negative ++;
//             }
//             else if(i>0){
//                 System.out.println("Postive number");
//                 positive ++;
//             }
//             else{
//                 System.out.println("Zero");
//                 zeros ++;
//             }
        
//         }
//         System.out.println("Positive num count : "+ positive);
//         System.out.println("Negative num count : "+ negative);
//         System.out.println("Zero num count : "+ zeros);
//         sc.close();
//     }
// }

//x and n entered, find x^n

// public class exercise{
//     public static int calculatePower(int x, int n){
//         int res = 1;
//         for(int i = 1; i<= n ; i++){
//             res = res * x;
//         }
//         return res;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int x = sc.nextInt();
//         int n = sc.nextInt();
//         int result = calculatePower(x, n);
//         System.out.println(x + " to the power "+ n + " = "+ result); 
//         sc.close();
//     }
// }

//Find the GCD of two numbers
// public class exercise{
//     public static int findGcd(int a, int b){
//         while(b!=0){
//             int remainder = a % b ;
//             a = b;
//             b = remainder;
//         }
//         return a;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int gcd = findGcd(a, b);
//         System.out.println("GCD: "+ gcd);
//         sc.close();
//     }
// }

//Fibonacci series sum

public class exercise{
    public static void seriesPrint(int n){
        int a = 0;
        int b = 1;
        for(int i = 0; i< n ; i++){
            System.out.println(a);
            int next = a + b;
            a = b;
            b = next;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        seriesPrint(n);
        sc.close();
    }
}