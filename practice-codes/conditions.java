import java.util.*;
// public class conditions {
//     public static void main(String[] args) {
//         System.out.println("Enter ur age for verification");
//         Scanner sc = new Scanner(System.in);
//     int age = sc.nextInt();

//     if(age>18)
//     {
//         System.out.println("Adult");    
//     } else {
//         System.out.println("not an adult");
//     } 
//     sc.close();
//     }
    
// }


// public class conditions{
//     public static void main(String[] args) {
//         System.out.println("Enter a n b");
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         if(a==b){
//             System.out.println("Equal");
//         }
//         else if (a>b){
//             System.out.println("A is greater than B");
//         }
//         else {
//             System.out.println("B is greater than A");
//         }
//         sc.close();
//     }
// }


// public class conditions{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int button = sc.nextInt();
//         switch(button){
//             case 1: System.out.println("Hello");
//             break;
//             case 2 : System.out.println("Namaste");
//             break;
//             default : System.out.println("Hiee");
//         }
//         sc.close();
//     }
// }


//Homework problem 1

public class conditions{
    public static void main(String[] args) {
        System.out.println("Calculator !");
        System.out.println("Enter two numbers");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int op = sc.nextInt();
        int res;
        switch (op) {
            case 1: {
                res = a + b ;
                System.out.println("addition");
                System.out.println(res);
                break;
            }
            case 2:{
                res = a - b ;
                System.out.println("Substraction");
                System.out.println(res);
                break; }
            case 3: {
                res = a * b;
                System.out.println("Multiplication");
                System.out.println(res);
                break;
            }    
            case 4: {
                res = a / b;
                System.out.println("Division");
                System.out.println(res);
                break;
            }
            default:
                res = a%b;
                System.out.println("Mod");
                System.out.println(res);
                break;
        }

        sc.close();
    }
}