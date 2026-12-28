// class one{
//     public static void main(String args[]){
//         System.out.println("Let's GO!");
//         int n = 7;
//         double d = 2.4;
//         System.out.println(n +" "+ d);
//         System.out.println(n + d);
//         inner_function();
//     }
//     public static void inner_function()
//     {
//         System.out.println("Got into inner function! by calling this inner function in the outer fucntn");
//     }
// }

// class one{
//     public static void main(String[] args) {
//         int num1 = 2;
//         int num2 = 7;
//         int result1 = num1 + num2 ;
//         int result2 = num2 / num1 ; //quotient
//         int result = num2 % num1 ; //remainder
//         System.out.println(result1 + " " + result2 + " " + result);
//     }
// }

class keyboard{
    int keys = 100; //to make it "constant" add final before int
    String color;
    public void pressed()
    {
        System.out.println("Signal sent");
    }
    public void Gointohit()
    {
        System.out.println("Got hit!");
        keys = 70;
    }
}
class advkeyboard extends keyboard{
    public void numpress()
    {
        System.out.println("number selected");
    }
}
class demoo{
    public static void main(String[] args) {
        advkeyboard k1;
        k1 = new advkeyboard();
        System.out.println(k1.keys);
        k1.Gointohit();
        k1.pressed();
        k1.numpress();
        System.out.println(k1.keys);
        //can't use numpress with keyboard class  need to use advkeyboard and u can use advkeyborad for pressed, gointohit and numpress
    }
}

