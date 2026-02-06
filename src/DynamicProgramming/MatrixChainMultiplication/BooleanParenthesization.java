package DynamicProgramming.MatrixChainMultiplication;

import java.util.HashMap;
import java.util.Map;

public class BooleanParenthesization {
    // recursion
    private int evaluteExp(String str, int i, int j, boolean isTrue){
        // base case
        if( i > j) return 0;
        if( i == j){
            if(isTrue)
                return str.charAt(i) == 'T' ? 1 : 0;
            else
                return str.charAt(i) == 'F' ? 1 : 0;
        }
        // now move K
        int ans=0;
        for(int k=i+1;k<=j-1;k+=2){
            int lT = evaluteExp(str,i,k-1,true);
            int lF = evaluteExp(str,i,k-1,false);
            int rT = evaluteExp(str,k+1,j,true);
            int rF = evaluteExp(str,k+1,j,false);

            if(str.charAt(k) == '&'){
                ans += isTrue ? ( lT * rT ):( lF * rT + lT * rF + lF * rF);
            } else if(str.charAt(k) == '|'){
                ans += isTrue ? (lT*rT + lT*rF + lF*rT) :lF*rF;
            } else if(str.charAt(k) == '^'){
                ans += isTrue ? (lT*rF + lF*rT):(lT*rT + lF*rF);
            }
        }
        return ans;
    }

    static Map<String,Integer> mp;
    // memoization using hashmap
    private int evaluteExpMemo(String str, int i, int j, boolean isTrue){
        // base case
        if( i > j) return 0;
        if( i == j){
            if(isTrue)
                return str.charAt(i) == 'T' ? 1 : 0;
            else
                return str.charAt(i) == 'F' ? 1 : 0;
        }
        StringBuilder key = new StringBuilder();
        key.append(i + " " + j + " " + isTrue);
        if(mp.containsKey(key.toString())){
            return mp.get(key.toString());
        }
        // now move K
        int ans=0;
        for(int k=i+1;k<=j-1;k+=2){
            int lT = evaluteExpMemo(str,i,k-1,true);
            int lF = evaluteExpMemo(str,i,k-1,false);
            int rT = evaluteExpMemo(str,k+1,j,true);
            int rF = evaluteExpMemo(str,k+1,j,false);

            if(str.charAt(k) == '&'){
                ans += isTrue ? ( lT * rT ):( lF * rT + lT * rF + lF * rF);
            } else if(str.charAt(k) == '|'){
                ans += isTrue ? (lT*rT + lT*rF + lF*rT) :lF*rF;
            } else if(str.charAt(k) == '^'){
                ans += isTrue ? (lT*rF + lF*rT):(lT*rT + lF*rF);
            }
        }
        mp.put(key.toString(),ans);
        return  mp.get(key.toString());
    }

    public static void main(String[] args) {
        BooleanParenthesization exp = new BooleanParenthesization();
        String str = "T|T&F^T";
        int n = str.length();
        mp = new HashMap<>();
        int ans = exp.evaluteExpMemo(str,0,n-1,true);
        System.out.println(ans);
    }
}
