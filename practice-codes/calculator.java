// Question 1
//public class practice {
//     public static void main(String[] args) {
//         int a = 10;
//         double b = 3.5;
//         System.out.println(a+" "+b);
//         double sum = a + b;
//         System.out.println(sum);
//         double product = a * b ;
//         System.out.println(product);
//     }
// }
// Question 2 
public class calculator{
 int add(int a, int b){
    int sum = a+b;
    return sum;
 }
 int multiply(int a, int b){
    int pro = a*b;
    return pro;
 }
}
class Main {
    public static void main(String[] args) {
        int a = 6;
        int b = 4;
        calculator c = new calculator();
        int sum = c.add(a, b);
        int pro = c.multiply(a, b);
        System.out.println("Sum =" +" "+ sum);
        System.out.println("Product =" + " " + pro);
    }
}

//Non - Static -> need an obj to call 
//Static -> no need of obj to call 

// Question 3 

