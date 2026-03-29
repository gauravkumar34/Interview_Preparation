package DynamicProgramming.LongestCommonSubsequence;

public interface LCS_Problems {

    // Reverse Approach of LCS
    int lcs_reverse(String x, String y, int m, int n);

    // Memoizations Approach of LCS
    int lcs_memo(String x, String y, int m, int n, int[][]dp);

    //Top-Down Approach of LCS
    int lcs_topDown(String x, String y, int m, int n );

    // longest common substring
    int lcs_substring(String x, String y, int m, int n);

    // print Longest Common Subsequence
    String lcs_print(String x, String y, int m, int n);

    // Shortest Common SuperSequence
    int shortestCommonSuperSeqLen(String x, String y, int m, int n);

    // Minimum Number of Insertion and Deletion to convert String a to String b
    void noOfInsertionAndDeletion(String x, String y, int m, int n);

    // Longest Palindrome subsequence

    // Minimum number of delection in a String to make it a palindrome

    // Print Shortest Common SuperSequence
    String shortestCommonSuperSeqPrint(String s, String y, int m, int n);
    public int LongestRepeatingSubsequence(String s) ;
}
