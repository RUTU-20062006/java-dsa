//import java.util.Scanner;

public class patterns {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int m = sc.nextInt();
        // for(int i = 1; i <= n ; i++)
        // {
        //     for( int j = 1; j <= m; j++)
        //     {
        //          if(i ==1 || j ==1 || i ==n || j ==m)
        //          {
        //             System.out.print("*");
        //          }
        //          else {
        //             System.out.print(" ");
        //          }
        //     }
        //     System.out.println(); //for next line
        // }
        // sc.close();


        // int n = 4;
        // for( int i = 1; i<=n ; i++)
        // {
        //     for(int j = 1 ; j<=i ; j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println(); //for next line
        // }
        
        // int n = 4;
        // for(int i =n ; i >=1 ; i--)
        // {
        //     for(int j = 1; j <=i ; j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // int n = 4;
        // for(int i = 1; i<=n; i++){
        //     //space printing
        //     for(int j = 1; j<=n-i ; j++){
        //         System.out.print(" ");
        //     }
        //     //star printing
        //     for(int j = 1; j<=i ; j++)
        //     {
        //        System.out.print("*");
        //     }
        //     System.out.println();
        // }


        // to print : 1
                  //  1 2
                  //  1 2 3
                  //  1 2 3 4
                  //  1 2 3 4 5

        // int n = 5 ;
        // for(int i=1 ; i <= n ; i++)
        // {
        //     for(int j =1 ; j <= i ; j++){
        //          System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }
        

        // int n = 5;
        // for(int i =1 ; i <=n ; i++)
        // {
        //     for(int j =1 ; j <= n - i + 1; j++)
        //     {
        //         System.out.print(j + " ");
        //     }
        //     System.out.println();
        // }

        // //Butterfly pattern
        // int n = 4;
        
        // //upper half
        // for(int i = 1; i<=n ; i++){
        //     //1st star
        //     for(int  j = 1; j <=i ; j++){
        //         System.out.print("*");
        //     }
        //     //spaces
        //     int spaces = 2*(n-i);
        //     for(int j = 1; j<=spaces; j++){
        //         System.out.print(" ");
        //     }
        //     //2nd stars
        //     for(int j = 1; j<=i; j++)
        //     {
        //        System.out.print("*");
        //     }
        //     System.out.println();
        // }
        // //lower half
        // for(int i = n; i>=1 ; i--){
        //     //1st star
        //     for(int  j = 1; j <=i ; j++){
        //         System.out.print("*");
        //     }
        //     //spaces
        //     int spaces = 2*(n-i);
        //     for(int j = 1; j<=spaces; j++){
        //         System.out.print(" ");
        //     }
        //     //2nd stars
        //     for(int j = 1; j<=i; j++)
        //     {
        //        System.out.print("*");
        //     }
        //     System.out.println();
        // }
        


        //solid rhombus
        // int n =5;

        // for(int i = 1; i <= n; i++ ){
        //     for(int j = 1; j <= (n-i); j++ ){
        //         System.out.print(" ");
        //     }
        //     for(int j = 1; j<=n; j++){
        //         System.out.print("*");
        //     }
        //     for(int j = 1; j < i ; j++){
        //         System.out.print(" ");
        //     }
        //     System.out.println();
        // }

        // //number pyramid
        // int n = 5;
        // for(int i =1; i<=n ; i++){
        //     for(int j =1 ; j <= (n-i); j++){
        //         System.out.print(" ");
        //     }
        //     for(int j =1; j<=i; j++){
        //         System.out.print(i + " ");
        //     }
        //     System.out.println();
        // }


    //    //Palindrome pattern
    //    int n = 5;
    //    for(int i = 1 ;i<=n ;i++){
    //     for(int j =1 ; j<=(n-i); j++){
    //         System.out.print(" ");
    //     }
    //     for(int j = i ; j >=1 ; j--){
    //         System.out.print(j);
    //     }
    //     for(int j = 2; j <=i ;j++){
    //         System.out.print(j);
    //     }
    //     System.out.println();
    //    }


    //diamond pattern
    int n = 4;
    for(int i = 1; i <=n; i++){
       for(int j = 1; j<=(n-i); j++){
        System.out.print(" ");
       }
       for(int j = 1; j<=2*i-1; j++){
        System.out.print("*");
       }
       for(int j =1; j<=(n-i); j++){
        System.out.print(" ");
       }
       System.out.println();
    }
    for(int i = n; i >=1; i--){
       for(int j = 1; j<=(n-i); j++){
        System.out.print(" ");
       }
       for(int j = 1; j<=2*i-1; j++){
        System.out.print("*");
       }
       for(int j =1; j<=(n-i); j++){
        System.out.print(" ");
       }
       System.out.println();
    }
    }
}

