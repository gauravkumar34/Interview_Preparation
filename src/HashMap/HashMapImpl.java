package HashMap;


import java.util.*;

public class HashMapImpl implements HashMapI {

    @Override
    public List<int[]> findAllPairs(int[] nums, int target) {
        java.util.HashMap<Integer, Integer> mp = new java.util.HashMap<>();
        List<int[]> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int currsum = target - nums[i];
            if (mp.containsKey(currsum)) {
                result.add(new int[]{currsum, nums[i]});
                mp.put(currsum, mp.get(currsum) - 1);
            } else {
                // If complement is not found, increase the frequency of the current number
                mp.put(nums[i], mp.getOrDefault(nums[i], 0) + 1);
            }
        }
        return result;
    }

    @Override
    public int maxNumberOfBalloons(String text) {
//        b-1 a-1 l-2 o-2 n-1 s-1
        java.util.HashMap<Character, Integer> balloons = new java.util.HashMap<>();
        String charBalloons = "balloon";
        for (char c : charBalloons.toCharArray()) {
            balloons.put(c, 0);
        }
        for (char c : text.toCharArray()) {
            balloons.put(c, balloons.getOrDefault(c, 0) + 1);
        }
        int maxBalloons = Math.min(balloons.get('b'),
                Math.min(balloons.get('a'),
                        Math.min(balloons.get('n'),
                                Math.min(balloons.get('l') / 2,
                                        balloons.get('o') / 2))));

        return maxBalloons;
    }

    @Override
    public int numIdenticalPairs(int[] nums) {
        int ans = 0;
        java.util.HashMap<Integer, Integer> mp = new java.util.HashMap<>();
        for (int i = 0; i < nums.length; i++) {
//            if(mp.containsKey(nums[i])){
//                ans=ans+1;
//                mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
//            } else{
            int count = mp.getOrDefault(nums[i], 0);
            ans += count;
            mp.put(nums[i], count + 1);
//            }
        }
        return ans;
    }

    @Override
    public boolean isIsomorphic(String s, String t) {
//        if(s.length() != t.length()) return false;
//        Map<Character,Integer> mpS = new HashMap<>();
//        Map<Character,Integer> mpT = new HashMap<>();
//        for(int i=0; i<s.length();i++){
//            if(!mpS.containsKey(s.charAt(i))){
//                mpS.put(s.charAt(i),i);
//            }
//            if(!mpT.containsKey(t.charAt(i))){
//                mpT.put(t.charAt(i),i);
//            }
//            if(!mpS.get(s.charAt(i)).equals(mpT.get(t.charAt(i)))){
//                return false;
//            }
//        }
//        return true;

        Map<Character, Character> chars = new java.util.HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char sc = s.charAt(i);
            char tc = t.charAt(i);
            if (chars.containsKey(sc)) {
                if (chars.get(sc) != tc) {
                    return false;
                }
            } else if (chars.containsValue(tc)) {
                return false;
            }
            chars.put(sc, tc);
        }
        return true;
    }

    @Override
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        java.util.HashMap<Integer, Integer> mp = new java.util.HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (mp.containsKey(nums[i])) {
                if (Math.abs(i - mp.get(nums[i])) <= k) {
                    return true;
                }
                mp.put(nums[i], i);
            } else {
                mp.put(nums[i], i);
            }
        }
        return false;
    }

    @Override
    public int[] intersection(int[] nums1, int[] nums2) {
        java.util.HashMap<Integer, Integer> mp = new java.util.HashMap<>();
        HashSet<Integer> ans = new HashSet<>();
        for (int c : nums1) {
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }
        for (int c : nums2) {
            if (mp.containsKey(c)) {
                ans.add(c);
            }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    @Override
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> mp = new HashMap<>();

        for (String s : strs) {
            char tempArray[] = s.toCharArray();
            Arrays.sort(tempArray);
            String str = new String(tempArray);
            if (!mp.containsKey(str)) {
                mp.put(str, new LinkedList<>());
            }
            mp.get(str).add(s);
        }
        return new LinkedList<>(mp.values());
    }

    @Override
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        int prefixSum = 0;
        int ans = 0;
        mp.put(0, 1);
        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            int temp = prefixSum - k;
            if (mp.containsKey(temp)) {
                ans += mp.get(temp);
            }
            mp.put(prefixSum, mp.getOrDefault(prefixSum, 0) + 1);
        }
        return ans;
    }

    @Override
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> mp = new HashMap<>();

        for(char c : s.toCharArray())
            mp.put(c, mp.getOrDefault(c,0)+1);

        for(char c : t.toCharArray()){
            if(mp.containsKey(c))
                mp.put(c, mp.getOrDefault(c,0)-1);
            if(mp.containsValue(0)){
                mp.remove(c);
            }
        }
        return mp.size() == 0 ? true:false;
    }

    @Override
    public int maxPoints(int[][] points) {
        Map<Integer,Integer> mp = new HashMap<>();
        for (int i=0; i<points.length;i++){
            for(int j=i+1;j<points.length;j++){
                int deltaY = points[j][1] - points[i][1];
                int deltaX = points[j][0] - points[i][0];
                int m;
                if (deltaX == 0) {
                    m = Integer.MAX_VALUE;
                } else {
                    m = deltaY / deltaX;
                }
                System.out.println(m + " k");
                mp.put(m,mp.getOrDefault(m,0)+1);
            }
        }
        System.out.println(mp);
        int max = Integer.MIN_VALUE;
        for (Map.Entry<Integer,Integer> m : mp.entrySet()){
            max = Math.max(max,m.getValue());
        }
        return max;
    }

    @Override
    public int maxLen(int[] input) {
        int count=0;
        int ans=0;
        for(int i=0; i < input.length;i++){
            int preSum=0;
//            count=0;
            for (int j=i;j<input.length;j++){
                preSum += input[j];
                if(preSum == 0){
                    count = j-i+1;
                    ans = Math.max(ans,count);
                }
            }

        }
        return ans;
    }

    @Override
    public int LongestConsecutiveSequence(int[] input) {
        Set<Integer> set = new HashSet<>();
        for (int i : input)
            set.add(i);
        int ans=0;
        for (int i=0; i< input.length;i++){
            if(!set.contains(input[i]-1)){
                int length=1;
                while (set.contains(input[i]+length)){
                    length++;
                }
                ans = Math.max(ans,length);
            }
        }
        return ans;
    }
}
