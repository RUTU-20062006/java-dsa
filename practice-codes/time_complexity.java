public class time_complexity {
    public static void main(String[] args) {
        System.out.println("Time complexity and space complexity");
    //Time complexity :
    // Best case - Omega (1)
    // Average case - Theta((n+1)/2)
    // Worst case - Big O (n)
    // Master's theorem is related to time complexity

    //Time complexity for nested loop : O(n^2) {cuz two loops are there so u will multiply n * n with input only n so it will result to n^2}
    //Time complexity for nested loops with 2 diff inputs : O(n*m) {cuz there r two nested loops with input n and m so n*m can be the worst time complexity}
    //Time complexity for 2 separate loops with 2 diff inputs n and m : O(n+m)  here ex if n is 10^6 and m is 3 then m is negligible in front of n therefore it would only be O(n) in such cases.
    
    //Time complexities order : O(n)<O(n^2)<O(n^3)

    //Space complexity : In loops space is constant, In Arrays space increases as our input size increases !
    }
}
