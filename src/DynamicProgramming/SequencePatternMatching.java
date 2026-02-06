package DynamicProgramming;

public class SequencePatternMatching {

    // SequencePatternMatching
    public boolean isAisSequenceMatchToB(String a, String b, int m, int n){
        int[][] dp = new int[m+1][n+1];

        for(int i=0; i<m+1;i++)
            dp[i][0]=0;
        for(int j=1;j<n+1;j++)
            dp[0][j]=0;

        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                if(a.charAt(i-1) == b.charAt(j-1))
                    dp[i][j] = 1 + dp[i-1][j-1];
                else
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
            }
        }
        return dp[m][n] == a.length();
    }
//    https://www.geeksforgeeks.org/problems/form-a-palindrome2544/1
    public int findMinInsertions(String x) {
        String y = "";
        for (int i=x.length()-1;i>=0;i--){
            y=y + x.charAt(i);
        }
        int m =x.length(), n= y.length();
        int[][] dp = new int[m+1][n+1];
        for(int i=0;i<m+1;i++){
            dp[i][0] = 0;
        }
        for(int j=1;j<n+1;j++){
            dp[0][j] = 0;
        }
        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                if(x.charAt(i-1) == y.charAt(j-1))
                    dp[i][j]=1+dp[i-1][j-1];
                else
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
            }
        }
        return x.length() - dp[m][n];
    }
    public static void main(String[] args) {
        SequencePatternMatching match = new SequencePatternMatching();
        String a = "AXY", b = "ADXCPY";
        int m = a.length(), n=b.length();
//        match.isAisSequenceMatchToB(a,b,m,n)
        System.out.println(
                match.findMinInsertions("aabb")
        );
    }
}
