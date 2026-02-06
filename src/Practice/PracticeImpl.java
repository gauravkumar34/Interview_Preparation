package Practice;

import java.util.*;

public class PracticeImpl implements Practice{
    @Override
    public long zeroFilledSubarray(int[] nums) {
        long ZeroCount = 0;
        int count = 0;
        int n = nums.length;

        // Check each subarray starting at index `i`
        for (int i = 0; i < n; i++) {
            // Track contiguous zeroes starting from index `i`
            if(nums[i] == 0){
                count++;
            }
            else{
            ZeroCount += count*(count + 1L)/2;
            count=0;
            }
        }
        ZeroCount += count*(count + 1L)/2;

        return ZeroCount;
    }

    @Override
    public int firstMissingPositive(int[] nums) {
        // Burte Force O(n^2)
//        int track =1,max = -1;
//        for (int c : nums){
//            max = Math.max(max,c);
//        }
//        for (int i = 1; i<max;i++){
//            if(!findMissing(nums,i)){
//                return i;
//            }
//        }
//        return max+1;
        //Optimise O(nlogn)
//        Arrays.sort(nums);
//        if(nums.length == 1 && nums[0]==1)return 2;
//        int firstPo = 1;
//        for (int c : nums){
//            if(c>0){
//                if(firstPo == c)
//                    firstPo++;
//            }
//        }
//        return firstPo;

        // optimise in O(n)
//        public int firstMissingPositive(int[] nums) {
            int n = nums.length;
            boolean oneExists = false;
            for (int i = 0; i < n; i++) {
                if (nums[i] == 1) oneExists = true;
                if (nums[i] < 0 || nums[i] > n) {
                    nums[i] = 1;
                }
            }
            if(oneExists == false) return 1;
            for (int i = 0; i < n; i++) {
                int idx = Math.abs(nums[i]) - 1;
                if (nums[idx] > 0) {
                    nums[idx] = -nums[idx];
                }
            }
            for(int c= 0 ; c< nums.length;c++){
                if(nums[c] > 0) return c+1;
            }
            return n+1;
//        }
    }

    public boolean findMissing(int[] nums,int n){
        boolean res = false;
        for (int c : nums){
            if(c == n ){
                res = true;
                break;
            }
        }
        return res;
    }

    @Override
    public String convertZigzag(String s, int numRows) {
        if(numRows == 1) return s;
        StringBuilder result = new StringBuilder();
            int increment = 2*(numRows -1 ); // (numRows - 1)*2
        for (int i = 0; i <numRows; i++) {
            for (int j=i; j<s.length(); j+=increment){
                result.append(s.charAt(j));
                if(i != 0 && i != numRows-1 && (j + increment - 2 * i)<s.length()){ // (j + increment - 2 * i)
                    result.append(s.charAt(j + increment - 2 * i));
                }
            }
        }
        return result.toString();
    }

    @Override
    public int[] countBits(int num) {
        int[] ans = new int[num+1];
        for (int i = 0; i <=num; i++) {
            ans[i] = decimalToBinary(i);
//            System.out.println(ans[i]);
        }
        return ans;
    }
    private int decimalToBinary(int num){
        Stack<Integer> st = new Stack<>();

        // Number Should be positive
        while (num > 0) {

            // Pushing numbers inside stack that
            // are divisible by 2
            st.push(num % 2);
            // Dividing number by 2
            num = num / 2;
        }
        int oneCounts = 0;
        while (!(st.isEmpty())) {

            if(st.pop() == 1){
                oneCounts++;
            }
        }
        return oneCounts;

    //optimize way
//        int c=0;
//        while(n>0){
//            n=n&(n-1);
//            c++;
//        }
//        return c;
    }

    @Override
    public int reverseBits(int n){
        if (n == 0) return 0;

        int result = 0;
        for (int i = 0; i < 32; i++) {
            result <<= 1;
            if ((n & 1) == 1) result++;
            n >>= 1;
        }
        return result;
    }

    @Override
    public int findDuplicate(int[] nums) {
//        Input: nums = [1,3,4,2,2]
//        Output: 2
//      1. Approach
//        int result =-1;
//        Map<Integer,Integer> mp = new HashMap();
//        for (int i=0; i<nums.length;i++){
//           if(mp.containsKey(nums[i])){
//               return nums[i];
//           }
//           mp.put(nums[i],1);
//        }
//        return -1;
//        2. Approach
//        for (int i = 0; i < nums.length-1; i++) {
//            for (int j = i+1; j < nums.length ; j++) {
//                if(nums[i] == nums[j])
//                    return nums[i];
//            }
//        }
//        3. Approach ( Hare and Tortoise Algorithm )

        return -1;
    }

    @Override
    public int[] productExceptSelf(int[] nums) {
        int[] leftProduct = new int[nums.length];
        int[] rightProduct = new int[nums.length];
        int[] ans = new int[nums.length];
        leftProduct[0] = 1;
        rightProduct[nums.length-1] = 1;
        rightProduct[nums.length-1] = 1;
        int leftPr = 1;
        int rightPr = 1;
        for (int i=1; i<nums.length;i++){
            leftPr *=nums[i-1];
            leftProduct[i] = leftPr;
        }
        for (int i=nums.length-2; i>=0; i--){
            rightPr *=nums[i+1];
            rightProduct[i] = rightPr;
        }
        for (int i=0; i<rightProduct.length;i++){
            ans[i] = rightProduct[i]*leftProduct[i];
        }
        for (int i=0; i<ans.length;i++){
            System.out.println(rightProduct[i] + "r");
            System.out.println(leftProduct[i] + "l");
        }
        return new int[0];
    }
    @Override
    public int countPrimes(int n) {
//        int count=0;
//        for(int i=0;i<n;i++){
//            if(checkPrime(i)){
//            count +=1;
//            }
//        }
//        return count;
        if (n < 2) return 0;
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;

        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int count = 0;
        for (boolean prime : isPrime) {
            if (prime) count++;
        }

        return count;
    }

    @Override
    public int singleNumber(int[] nums) {
       HashMap<Integer,Integer> mp = new HashMap<>();
        for (int i=0; i<nums.length;i++){
            mp.put(
                    nums[i],
                    mp.getOrDefault(
                            nums[i],0
                    )+1
            );
        }
        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            if(entry.getKey() == 1){
                return entry.getValue();
            }
//            System.out.println(entry.getKey()+" : "+entry.getValue());
        }
        return 0;
    }

    @Override
    public int numSubarraysWithSum(int[] nums, int goal) {
        int left = 0,right=1;
        int sum = 0;
        int count=0;

        System.out.println(count);
        return count;
    }

    boolean checkPrime(int n){

        // Initialize a counter variable to
        // count the number of factors.
        int cnt = 0;

        // Loop through numbers from 1
        // to the square root of n.
        for(int i = 1; i <= Math.sqrt(n); i++){

            // If n is divisible by i
            // without any remainder.
            if(n % i == 0){

                // Increment the counter.
                cnt = cnt + 1;

                // If n is not a perfect square,
                // count its reciprocal factor.
                if(n / i != i){
                    cnt = cnt + 1;
                }
            }
        }

        // If the number of
        // factors is exactly 2.
        if(cnt == 2){
            // Return true, indicating
            // that the number is prime.
            return true;
        }
        // If the number of
        // factors is not 2.
        else{
            // Return false, indicating
            // that the number is not prime.
            return false;
        }
    }


}
