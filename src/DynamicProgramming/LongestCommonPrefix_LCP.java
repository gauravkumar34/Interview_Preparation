package DynamicProgramming;

import java.util.Arrays;

public class LongestCommonPrefix_LCP {
//    https://leetcode.com/problems/find-the-string-with-lcp/?envType=daily-question&envId=2026-03-28
    public String findTheString(int[][] lcp) {
        int n = lcp.length;

        StringBuilder word = new StringBuilder();
        while (word.length() < n) {
            word.append('$'); // Or '0', etc.
        }


        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(lcp[j][i] != 0){
                    word.setCharAt(i,word.charAt(j));
                    break;
                }
            }

            if(word.charAt(i) == '$'){
                boolean[] forbidden = new boolean[26];

                Arrays.fill(forbidden,false);

                for(int j=0;j<i;j++) {
                    if(lcp[j][i] == 0 && word.charAt(j) != '$') {
                        forbidden[word.charAt(j) - 'a'] = true;
                    }
                }

                for(int idx=0; idx<26;idx++){
                    if(forbidden[idx] == false){
                        word.setCharAt(i,(char)(idx+'a'));
                        break;
                    }
                }

                if(word.charAt(i) == '$')
                    return "";
            }
        }

        return Arrays.deepEquals(findLCPofString(word.toString()),lcp) ? word.toString():"";
    }
    private int[][] findLCPofString(String s){

        int n = s.length();
        int[][] dp = new int[n][n];

        // last col and row
        for(int i=0;i<n;i++){
            dp[i][n-1] = (s.charAt(i) == s.charAt(n-1) )? 1:0;
            dp[n-1][i] = (s.charAt(i) == s.charAt(n-1) )? 1:0;
        }

        for(int i=n-2;i>=0;i--){
            for(int j=n-2;j>=0;j--){

                if(s.charAt(i) != s.charAt(j)){
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = 1 + dp[i+1][j+1];
                }
            }
        }
        for(int[] d :dp)
            System.out.println(Arrays.toString(d));
        return dp;
    }

    public static void main(String[] args) {
        LongestCommonPrefix_LCP lcp = new LongestCommonPrefix_LCP();
        lcp.findLCPofString("aaaa");

    }
}
