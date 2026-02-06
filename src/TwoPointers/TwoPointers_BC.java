package TwoPointers;

import java.util.HashMap;
import java.util.Map;

public class TwoPointers_BC {
    static int removeDuplicates(int[] nums){
        int slow =0;
        for(int fast =1; fast < nums.length;fast++){
            if(nums[slow] != nums[fast]){
                slow++;
                nums[slow] = nums[fast];
            }
        }
        for (int i=0;i<slow+1;i++){
            System.out.print(nums[i] + " ");
        }
        return slow+1;
    }
    static int longestSubStringInString(String s){
        if(s.length() == 0) return 0;
        int max = 0;
        Map<Character, Integer> mp = new HashMap<>();
        char[] array = s.toCharArray();
        int left =0; int right =0;
        for(; right < array.length;right++){
            int idx = mp.getOrDefault(array[right],-1);
            if(idx != -1 && idx >= left){
                System.out.println(mp.get(array[right]));
                max = Math.max(max,( right - 1 - left + 1));
                left = mp.get(array[right])+1;
            }
            mp.put(array[right],right);
        }
        return Math.max(max,( right - 1 - left + 1));
    }
    static String minWindow(String s, String t){
        if(s.length() < t.length()) return "";
        String result = "";
        Map<Character,Integer> mp = new HashMap<>();
        for (char c : t.toCharArray()){
            mp.put(c,mp.getOrDefault(c,0)+1);
        }
        int l=0;
        int r=0;
        int left=0, right=0, min=Integer.MAX_VALUE,required = mp.size();
        char[] charArray = s.toCharArray();
        while (r < charArray.length){
            char c = charArray[r];
            if(mp.containsKey(charArray[r])){
                mp.put(c, mp.get(c) - 1);
                if (mp.get(c) == 0) {
                    required--;
                }
            }
            r++;
            while (required == 0){
                if(r - l  < min ){
                    min = r - l ;
                    left = l;
                }
                char charLeft = charArray[left];
                if(mp.containsKey(charLeft)){
                    mp.put(charLeft,mp.get(charLeft)+1);
                    if(mp.get(charLeft) > 0)
                        required++;
                }
                l++;
            }
        }
        if (min == Integer.MAX_VALUE) {
            return ""; // no valid window found
        }
        return s.substring(left, left + min);
    }
    public static void main(String[] args) {
//        removeDuplicates(new int[]{1,2,3,3,4,4,5});
    String ans=    minWindow("A","A");
        System.out.println(ans);
    }
}
