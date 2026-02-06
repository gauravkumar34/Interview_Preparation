package Stream;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Coding {
//    Write a Java Program to reverse a string without using String inbuilt function.
    public void reverseString(String str){
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length-1;
        while (left<=right){
            char temp = chars[left];
            chars[left] = chars[right];
             chars[right]=temp;
             left++;
             right--;
        }
        String ans = new String(chars);
        System.out.println(ans);
    }
    public void swapTwoNumber(int a, int b){
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println(a + " " + b);
    }

    Map<String, Integer> countWords(String input){
        String[] words = input.split("\\s");
        Map<String,Integer> ans = new HashMap<>();
        for (String s :words){
                ans.put(s,ans.getOrDefault(s,0)+1);
        }
        return ans;
    }
    ArrayList<Integer> fibonacciSeries(int n){
        int n1=0,n2=1,n3=0;
        ArrayList<Integer> series = new ArrayList<>();
        for(int i=0; i<n;i++){
            n3 = n1+n3;
            series.add(n3);
            n1=n2;
            n2=n3;
        }
        System.out.println(series.size());
        return series;
    }
    boolean checkPrime(int n){
        if(n<=1) return false;
        if(n==2) return true;
        if (n % 2 == 0) return false;
        for(int i=3; i<Math.sqrt(n);i+=2){
            if(n%i==0) return false;
        }
        return true;
    }
    int factorial(int n){
        if(n<1) return 0;
        int fac = 1;
        for (int i=1;i<=n;i++){
            fac*=i;
        }
        return fac;
    }
//    Armstrong number.
    public static void main(String[] args) {
        Coding c = new Coding();
//        c.reverseString("Gaurav");
//        c.swapTwoNumber(10,12);
//        c.countWords("hello hello gaurav saurav gaurav");
//        c.fibonacciSeries(2);
//        System.out.println(c.checkPrime(8));
        System.out.println(c.factorial(5));
    }
}
