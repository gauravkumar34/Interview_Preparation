package Arrays;

public class MooreAlgorithm {
    /**
     * Moore’s Algorithm (Boyer–Moore Majority Vote Algorithm)
     * if any element present more than n/2 times
     * we return that element
     * how?
     * if count == 0 then candinate is nums[i]
     * if candinate == nums[i] count++;
     * else count--;
     *
     * **/
    private static int majorityElement(int[] nums){
        int candidate = 0;
        int count = 0;
        for(int num : nums){
            if(count == 0)
                candidate = num;
            if(candidate == num)
                count++;
            else
                count--;
        }
        // Verification step
        count = 0;
        for (int num : nums) {
            if (num == candidate) {
                count++;
            }
        }

        if (count > nums.length / 2) {
            return candidate;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {2,2,1,1,1,2,2};
        int majEle = majorityElement(nums);
        System.out.println(majEle);
    }
}
