package SlidingWindow;

import java.util.*;
import java.util.stream.Collectors;

public class SlidingWindowImpl implements SlidingWindow{
    public double maxSubArrayForAWindow(int[] nums,int k){
        int i=0,j=0; double sum=0,max=Integer.MIN_VALUE;
        while (j<nums.length){
            sum += nums[j];
            if(j-i+1 < k) j++;
            else if(j-i+1 == k){
                max = Math.max(sum,max);
                sum -=nums[i];
                i++;
                j++;
            }
        }
        return max/k;
    }
    public int[] findFirstNegativeSubArrayForAWindow(int[] nums,int k){
        int i=0,j=0; double sum=0,max=Integer.MIN_VALUE;
        Queue<Integer> queue = new LinkedList<>();
        ArrayList<Integer> li = new ArrayList<>();
        while (j<nums.length){
            if(nums[j]<0){
                queue.offer(nums[j]);
            }
            if(j-i+1 < k) j++;
            else if(j-i+1 == k){
                if(queue.size() ==0 ) li.add(0);
                else{
                    li.add(queue.peek());
                    if(nums[i] == queue.peek()){
                        queue.poll();
                    }
                }
                i++;
                j++;
            }
        }
        System.out.println(li);
        return li.stream().mapToInt(Integer::intValue).toArray();
    }
    /*   Anagram Check (in programming):
       You can also check if two strings are anagrams of each other by ensuring:
       Both strings have the same length.
       Both strings contain the same characters, with the same frequency. */
    public int findCountOccurrencesOfAnagrams(String str, String s){
//        forxxorfxaofr for
        int result=0,k=s.length(),i=0,j=0;
        Map<Character,Integer> mp = new HashMap<>();
        for(char r : s.toCharArray()){
            mp.put(r,mp.getOrDefault(r,0)+1);
        }
        int count=mp.size();
        while (j<str.length()){
            //calculations
            if(mp.containsKey(str.charAt(j))){
                mp.put(str.charAt(j), mp.get(str.charAt(j)) - 1);
                if(mp.get(str.charAt(j))==0){
                    count--;
                }
            }
            if(j-i+1<k)j++;
            else if(j-i+1== k){
                if(count==0){
                    result++;
                }
                if(mp.containsKey(str.charAt(i))){
                    mp.put(str.charAt(i),mp.get(str.charAt(i))+1);
                    if(mp.get(str.charAt(i))==1) count++;
                }
                i++;
                j++;
            }
        }
        return result;
    }

    public int minSubArrayLen(int[] nums,int target) {
//        arr = [1,1,1,1,1,1,1,1] target = 7
        nums = new int[]{1,2,3,4,5};
        target = 11;
        int i=0,j=0,sum=0,max = Integer.MAX_VALUE;
        while (j<nums.length) {
            sum += nums[j];
            while (sum >=target){
                max= Math.min(max, j-i+1);
                sum -=nums[i];
                i++;
            }
            j++;
        }
        return  max == Integer.MAX_VALUE ? 0 :max;
    }
    public int[] maxSubArrayLen(int[] nums,int k) {
//        arr = [2,3,1,2,4,3] target = 7
        int i=0,j=0,sum=0,max=Integer.MIN_VALUE;
        ArrayList<Integer> result = new ArrayList<>();
        while (j<nums.length){
            max = Math.max(max,nums[j]);
            if(i-j+1<k)j++;
            else if(i-j+1==k){
                result.add(max);
                i++;
                j++;
            }
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
    public int[] maxSlidingWindow(int[] nums, int k) {
        ArrayList<Integer> result = new ArrayList<>();
        int i=0,j=0;
        Deque<Integer> deque = new LinkedList<>();
        while (j<nums.length){
            if(deque.size() ==0)
                deque.offer(nums[j]);
            else{
                while (deque.size()>0 && deque.peekLast()<nums[j]){
                    deque.removeLast();
                }
                deque.offer(nums[j]);
            }
            if(j-i+1 < k) j++;
            else if(j-i+1 == k){
                result.add(deque.peekFirst());
                if(deque.peekFirst() == nums[i])
                    deque.removeFirst();
                i++;
                j++;
            }
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public int largestSubArrayK(int[] nums, int target){
        int i=0,j=0,sum=0,max = Integer.MIN_VALUE;
        while (j<nums.length){
            sum+=nums[j];
            if(sum<target){
                j++;
            }
            else if(sum == target){
                max = Math.max(max, j-i+1);
                j++;
            }
            else{
                if(sum > target){
                    while (sum> target){
                        sum -=nums[i];
                        i++;
                    }
                }
                j++;
            }
        }
        return max;
    }
    public int longest_k_unique_characters(String s, int k) {
//        https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/0
        int max =Integer.MIN_VALUE,i=0,j=0;
        Map<Character,Integer> mp = new HashMap<>();
        while (j<s.length()){
            mp.put(s.charAt(j),mp.getOrDefault(s.charAt(j), 0) + 1);
            if(mp.size()<k) j++;
            else if(mp.size() == k){
                max = Math.max(max,j-i+1);
                j++;
            }
            else if(mp.size()>=k){
                while (mp.size()>k){
                    mp.put(s.charAt(i), mp.get(s.charAt(i)) - 1);
                    if(mp.get(s.charAt(i))==0){
                        mp.remove(s.charAt(i));
                    }
                    i++;
                }
                j++;
            }
        }
        return max == Integer.MIN_VALUE? -1 :max;
    }
    public int longest_all_unique_characters(String s) {
//        https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/0
        int max =Integer.MIN_VALUE,i=0,j=0;
        Map<Character,Integer> mp = new HashMap<>();
        while (j<s.length()){
            mp.put(s.charAt(j),mp.getOrDefault(s.charAt(j), 0) + 1);
//            if(mp.size()<j-i+1) j++;
            if(mp.size() == j-i+1){
                max = Math.max(max,j-i+1);
                j++;
            }
            else if(mp.size() < j-i+1){
                while (mp.size() < j-i+1){
                    mp.put(s.charAt(i), mp.get(s.charAt(i)) - 1);
                    if(mp.get(s.charAt(i))==0){
                        mp.remove(s.charAt(i));
                    }
                    i++;
                }
                j++;
            }
        }
        return max == Integer.MIN_VALUE? -1 :max;
    }
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Fill frequency map
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Sort frequency map by values (frequency), in descending order
        Map<Integer, Integer> sortedMap = frequencyMap.entrySet().stream()
                .sorted((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue())) // Sort by frequency, descending
                .collect(Collectors.toMap(Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new)); // Maintain insertion order (sorted)

        // Prepare result list
        ArrayList<Integer> ans = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : sortedMap.entrySet()) {
            if (ans.size() < k) {
                ans.add(entry.getKey()); // Add the key (element) to result
            } else {
                break; // Stop once we have k elements
            }
        }
        System.out.println(ans);
        // Convert ArrayList to int[] and return
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
    public int lengthOfLongestSubstring(String s) {
        s="au";
        int result = Integer.MIN_VALUE,start=0,end=0;
        if(s.length() == 0) return 0;
        if(s.length() == 1) return 1;
        // s = "abcabcss";
        HashSet<Character> characterHashSet= new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            if(characterHashSet.contains(s.charAt(i))){
//                end = Math.max(characterHashSet.get(s.charAt(i))+1,end);
//                end = 1;
                while (end < i && characterHashSet.contains(s.charAt(i))) {
                    characterHashSet.remove(s.charAt(end));
                    end++;
                }
            }
//            end++;
            characterHashSet.add(s.charAt(i));
            result = Math.max(result, i - end + 1);
        }
        return result;
    }

    public int totalElements(int[] arr,int k) {
//        https://www.geeksforgeeks.org/problems/fruit-into-baskets-1663137462/1
        // code here
        int max =0,i=0,j=0;
        if(arr.length <k) return arr.length;
        HashMap<Integer, Integer>  mp = new HashMap<>();
        while (j<arr.length){
            mp.put(arr[j],mp.getOrDefault(arr[j],0)+1);
            if(mp.size() == k){
                max = Math.max(max,j-i+1);
            }
            else if(mp.size() > k){
                while (mp.size()>k){
                    mp.put(arr[i], mp.get(arr[i]) - 1);
                    if(mp.get(arr[i])==0){
                        mp.remove(arr[i]);
                    }
                    i++;
//                i++;
                }
            }
            j++;
        }

        return max;
    }
    public int characterReplacement_BruteForce(String s, int k) {
        int maxlength=0;
        for (int i = 0; i < s.length(); i++) {
            int[] hm = new int[26];
            int change = 0,maxfr = 0;
            for (int j = i; j < s.length(); j++) {
                hm[s.charAt(j) - 'A']++;
                maxfr = Math.max(maxfr,hm[s.charAt(j) - 'A']);
                change = (j-i+1) - maxfr;
                if(change <=  k){
                    maxlength = Math.max(maxlength,j-i+1);
                } else{
                    break;
                }
            }
        }
        return maxlength;
    }

    public void nextPermutation(int[] nums) {

        int n = nums.length;

        int g_index = -1;

        for (int i=n-1; i>0;i--){
            if(nums[i-1] < nums[i]){
                g_index = i-1;
                break;
            }
        }
        if(g_index!=-1){
            int swap_index = g_index;
            for (int i=n-1; i>=g_index+1 ;i--){
                if(nums[i] > nums[g_index]){
                    swap_index = i;
                    break;
                }
            }
            swap(nums,g_index,swap_index);
        }
        reverse(nums,g_index+1,nums.length-1);
//        printArray(nums);
    }

    public int[] swap(int[] arr,int pos1, int pos2){
        System.out.println(pos1+ " " +pos2);
        int temp = arr[pos1];
        arr[pos1] = arr[pos2];
        arr[pos2] = temp;
        return arr;
    }
    public int[] reverse(int[] arr,int index_1, int index_2){
        while (index_1 < index_2) {
            // Swap elements at index_1 and index_2
            int temp = arr[index_1];
            arr[index_1] = arr[index_2];
            arr[index_2] = temp;

            // Move towards the middle
            index_1++;
            index_2--;
        }
        return arr;
    }
    @Override
    public long maximumSubarraySum(int[] nums, int k) {
        
        return 0;
    }

    @Override
    public List<Integer> findAnagrams(String s, String p) {
        Map<Character,Integer> mp = new HashMap<>();
        for(char i : p.toCharArray()){
            mp.put(i,mp.getOrDefault(i,0)+1);
        }
        List<Integer> result = new ArrayList<>();
        int i = 0,j=0,k=p.length();
        int countMap = mp.size();
        while (j<s.length()){
            if(mp.containsKey(s.charAt(j))){
                mp.put(s.charAt(j),mp.get(s.charAt(j))-1);
                System.out.println(mp.get(s.charAt(j)));
                if(mp.get(s.charAt(j))==0){
                    countMap--;
                }
            }
            if(j-i+1<k)j++;
            else if(j-i+1 == k){
                if(countMap==0){
                    result.add(i);
                }
                if(mp.containsKey(s.charAt(i))){
                    mp.put(s.charAt(i),mp.get(s.charAt(i))+1);
                    if(mp.get(s.charAt(i))==1)countMap++;
                }
                i++;
                j++;
            }
        }
        return result;
    }

    @Override
    public boolean checkInclusion(String p, String s) {
        Map<Character,Integer> mp = new HashMap<>();
        for(char i : p.toCharArray()){
            mp.put(i,mp.getOrDefault(i,0)+1);
        }
        boolean result = false;
        int i = 0,j=0,k=p.length();
        int countMap = mp.size();
        while (j<s.length()){
            if(mp.containsKey(s.charAt(j))){
                mp.put(s.charAt(j),mp.get(s.charAt(j))-1);
                if(mp.get(s.charAt(j))==0){
                    countMap--;
                }
            }
            if(j-i+1<k)j++;
            else if(j-i+1 == k){
                if(countMap==0){
                   return true;
                }
                if(mp.containsKey(s.charAt(i))){
                    mp.put(s.charAt(i),mp.get(s.charAt(i))+1);
                    if(mp.get(s.charAt(i))==1)countMap++;
                }
                i++;
                j++;
            }
        }
        return false;
    }
    @Override
    public int k_differnce(int[]  input,int k){
        Arrays.sort(input);
        int l = 0, r = l+1, pair=0;
        while( r < input.length){
            if(input[r] == input[r-1]){
                r++;
                l++;
            }
            int k_diff = Math.abs(input[l] - input[r]);
            if(k_diff == k){
                pair++;
                l++;r++;
            }
            else if( k_diff > k ){
                l++;
            } else{
                r++;
            }
        }
        return pair;
    }

    @Override
    public List<List<Integer>> solve(int[] input1, int[] input2, int k) {

        for(int i=0; i < input1.length;i++){
            for (int j=0; j < input2.length;j++){

            }
        }
        return List.of();
    }


//    }
}
