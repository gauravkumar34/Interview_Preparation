package Recursion.Kunal;
//https://www.youtube.com/watch?v=JxILxTwHukM&list=PL9gnSGHSqcnr_DxHsP7AW9ftq0AtAyYqJ&index=27
public class Recursion_Level1 {
    void printNumberFromNto1(int n){
        if(n==0){
            return;
        }
        System.out.println(n); // 5 4 3 2 1
        printNumberFromNto1(n-1);
    }
    void printNumberFrom1toN(int n){
        if(n==0){
            return;
        }
        printNumberFrom1toN(n-1);
        System.out.println(n); // 1 2 3 4 5
    }
    int printProductFromNto1(int n){
        // factorial
        if(n <=1 )return 1;
        return n * printProductFromNto1(n-1);
    }
    int printSumOfNNumbers(int n){
        //sum
        if(n <=1) return 1;
        return n + printSumOfNNumbers(n-1);
    }
    int printSumOfDigit(int n){
        if(n==0) return 0;
        return n%10 + printSumOfDigit(n/10);
    }
    int printProductOfDigit(int n){
        if(n<=1) return 1;
        return n%10 * printProductOfDigit(n/10);
    }
    static int sum =0;
    int reverseNumber(int n){
        if(n ==  0) return 0;
        int rem = n%10;
        sum = sum * 10 + rem;
        return reverseNumber(n/10);
    }
    boolean palindrome(int n){
        if(n ==  reverseNumber(n))
            return true;
        return false;
    }
    static int count=0;
    static int count(int n) {
        return helper(n, 0);
    }
    private static int helper(int n, int c) {
        if (n == 0) {
            return c;
        }

        int rem = n % 10;
        if (rem == 0) {
            return helper(n/10, c+1);
        }
        return helper(n/10, c);
    }
    public static void main(String[] args) {
        Recursion_Level1 r = new Recursion_Level1();
//        r.printNumberFrom1toN(5);
//        System.out.println(count(30210004));
    }
}
