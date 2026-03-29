package DynamicProgramming.LongestCommonSubsequence;

public class LCS_Problems_Impl implements LCS_Problems{

    @Override
    public int lcs_reverse(String x, String y, int m, int n) {
        if( m == 0 || n == 0)
            return 0;
        if(x.charAt(m-1) == y.charAt(n-1))
            return 1+ lcs_reverse(x,y,m-1,n-1);
        return Math.max(lcs_reverse(x,y,m-1,n),lcs_reverse(x,y,m,n-1));
    }

    @Override
    public int lcs_memo(String x, String y, int m, int n, int[][] dp) {
        if( m == 0 || n == 0)
            return 0;
        if(x.charAt(m-1) == y.charAt(n-1))
            return dp[m][n] = 1 + lcs_memo(x,y,m-1,n-1,dp);
        return dp[m][n] = Math.max(lcs_memo(x,y,m,n-1,dp),lcs_memo(x,y,m-1,n,dp));
    }

    @Override
    public int lcs_topDown(String x, String y, int m, int n) {
//        dp[i][j] will be the lcs at ith and jth positions
        int[][] dp = new int[m+1][n+1];
        // base cases
        for(int i=0;i<m+1;i++)
            dp[i][0] = 0;
        for(int j=1;j<n+1;j++)
            dp[0][j] = 0;

        // choice diagram impl
        for(int i=1; i< m+1;i++){
            for(int j=1;j<n+1;j++){
                // if x[i-1] == y[j-1] then add 1 and return with i-1, j-1;
                if(x.charAt(i-1) == y.charAt(j-1))
                    dp[i][j] = 1 + dp[i-1][j-1];
                else // return max of [i-1][j] || [i][j-1]
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
            }
        }
        // return ans dp[n][m] because ques asked to return at m and n th positions
        return dp[m][n];
    }

    @Override
    public int lcs_substring(String x, String y, int m, int n) {
        int[][] dp =  new int[m+1][n+1];

        // dp[i][j] is the longest common substring at ith and jth positions of strings
        for(int i=0 ;i < m+1;i++)
            dp[i][0] = 0;
        for(int j=1;j<n+1;j++)
            dp[0][j] = 0;

        int maxString =Integer.MIN_VALUE;
        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                // if x[i-1] == y[j-1] then increase by 1 and return i-1 and j-1;
                if(x.charAt(i-1) == y.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                    maxString = Math.max(maxString,dp[i][j]);
                } else{
                    dp[i][j] = 0;
                }
            }
        }

        return maxString;
    }

    @Override
    public String lcs_print(String x, String y, int m, int n) {
        StringBuilder result = new StringBuilder();
        int[][] dp = new int[m+1][n+1];
        for(int i=0;i<m+1;i++)
            dp[i][0]=0;
        for(int j=0;j<n+1;j++)
            dp[0][j]=0;

        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                if(x.charAt(i-1) == y.charAt(j-1))
                    dp[i][j] = 1 + dp[i-1][j-1];
                else
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
            }
        }

        // iterate from i=m,j=n to i=0,j=0;
        int i=m,j=n;

        while(i>0 && j>0){
                if(x.charAt(i-1) == y.charAt(j-1)) {
                    result.append(x.charAt(i-1));
                    i--;j--;
                } else{
                    if(dp[i-1][j] < dp[i][j-1]){
                        j--;
                    } else{
                        i--;
                    }
                }
        }
        return result.reverse().toString();
    }

    @Override
    public int shortestCommonSuperSeqLen(String x, String y, int m, int n) {
        // x - geek y - eke;  geeke -> both x and y can be make with output String;
        int lcs_topDownLen = lcs_topDown(x,y,m,n);
        // find first LCS of two string and then
        // sum of all two string - (subtract) lcs;
        return m + n - lcs_topDownLen;
    }

    @Override
    public void noOfInsertionAndDeletion(String x, String y, int m, int n) {
        // x = heap; y = pea; now find no of insertion and deletion to make x to y;
        int lcs_topDownLen = lcs_topDown(x,y,m,n);
        // find lcs of x and y i.e (2 ("ea"));
        // now subtract m - lcs = deletion
        // subtract n - lcs = deletion

        System.out.println("Insertion: "+(n - lcs_topDownLen));
        System.out.println("Deletion: "+(m - lcs_topDownLen));


    }

    @Override
    public String shortestCommonSuperSeqPrint(String x, String y, int m, int n) {
        int[][] dp = new int[m+1][n+1];
        // base cases
        for(int i=0; i<m+1;i++)
            dp[i][0]=0;
        for(int j=0;j<n+1;j++)
            dp[0][j]=0;
        // LCS dp array
        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                if(x.charAt(i-1) == y.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        StringBuilder result = new StringBuilder();
        int i=m,j=n;
        while(i >0  && j >0){
            if(x.charAt(i-1) == y.charAt(j-1)){
                result.append(x.charAt(i-1));
                i--;j--;
            } else {
                if(dp[i-1][j] > dp[i][j-1]){
                    result.append(x.charAt(i-1));
                    i--;
                } else if(dp[i-1][j] <= dp[i][j-1]){
                    result.append(y.charAt(j-1));
                    j--;
                }
            }
        }
//        while(i>0){
//            result.append(x.charAt(i-1));
//            i--;
//        }
//        while(j>0){
//            result.append(y.charAt(j-1));
//            j--;
//        }
        return result.reverse().toString();
    }

    @Override
    public int LongestRepeatingSubsequence(String s) {
        return 0;
    }


    public static void main(String[] args){
        String x = "bbbaaaba";
        String y = "bbababbb";
        int m = x.length(), n = y.length();
        int[][] dp = new int[m+1][n+1];
        LCS_Problems lcs = new LCS_Problems_Impl();
//        int result = lcs.shortestCommonSuperSeqLen(x,y,m,n);
        String resultString = lcs.shortestCommonSuperSeqPrint(x,y,m,n);
//        lcs.noOfInsertionAndDeletion(x,y,m,n);
        System.out.println(resultString);
    }
}
