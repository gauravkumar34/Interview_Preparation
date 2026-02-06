package String;

import java.util.Arrays;

public class StringLCImpl implements StringLC{
    @Override
    public String removeOuterParentheses(String s) {
       int count = 0;
       String ans = "";
        for (char c:s.toCharArray()) {
            if(c == '('){
                if(count>0)
                    ans+=c;
                count++;
            }
            else if(c== ')'){
                count--;
                if(count>0)
                    ans+=c;
            }
        }
        return ans;
    }
    @Override
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int l =0;
        int count =0,currentSum=0;
        for (int r = 0;r<nums.length;r++){
            currentSum += nums[r];
            while (nums[r] * (r - l + 1) - currentSum > k){
                currentSum -= nums[l];
                l++;
            }
            count = Math.max(count, r - l + 1);
//            r++;
        }
        return count;
    }
}
