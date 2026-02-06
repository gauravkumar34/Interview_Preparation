package Practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// -->> https://algomaster.io/practice/dsa-patterns
public interface Practice {
    long zeroFilledSubarray(int[] nums);
    int firstMissingPositive(int[] nums);
//    https://leetcode.com/problems/zigzag-conversion
    String convertZigzag(String s, int numRows);
    int[] countBits(int n);
    int reverseBits(int n);
// vvp    https://leetcode.com/problems/find-the-duplicate-number/
    int findDuplicate(int[] nums);
//    https://leetcode.com/problems/product-of-array-except-self/
    public int[] productExceptSelf(int[] nums);
///    Use Sieve of Eratosthenes.
    public int countPrimes(int n);
//    https://leetcode.com/problems/single-number-ii/?envType=problem-list-v2&envId=array
    public int singleNumber(int[] nums);
//    https://leetcode.com/problems/binary-subarrays-with-sum/
    public int numSubarraysWithSum(int[] nums, int goal);
}
