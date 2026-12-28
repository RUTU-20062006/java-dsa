import java.util.*;
public class loops {
    public static void main(String[] args) {
        // for(int i = 0 ; i<10; i=i+1)
        // {
        //     System.out.println(i);
        // }

        // int i = 0;
        // while(i < 10){
        //     System.out.println(i);
        //     i ++;
        // }

        // int i = 0;
        // do {
        //     System.out.println(i);
        //     i++;
        // } while (i <10);

        //1st n natural numers sum
        // System.out.println("Enter the n value");
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int sum = 0;
        // for(int i = 1 ; i <= n ; i++)
        // {
        //     sum = i + sum ;
        // }
        // System.out.println(sum);

        //tables of a number n enetered by user
        System.out.println("Enter n");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0 ; i<11; i++){
            System.out.println(n*i);
        }
        sc.close();
    }
    
}
