package BinarySearch;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class BinarySearchImpl implements BinarySearch{

    @Override
    public int binarySearch(int[] nums, int k){
        int s=0,e=nums.length-1;
        int index=-1;
        while (s<=e){
            int m = s + (e-s)/2;
            if(nums[m] == k) return m;
            else if(nums[m] > k ) e = m-1;
            else s = m+1;
        }
        return index;
    }

    @Override
    public int binarySearchRecursion(int[] nums, int target, int low, int high) {
        if(low > high) return -1;
        int mid = low + (high - low)/2;
        if(nums[mid] == target) return mid;
        else if(nums[mid] <  target) return binarySearchRecursion(nums,target,mid+1,high);
        else return binarySearchRecursion(nums,target,low,mid-1);
    }

    @Override
    public int findFirstOccurrence(int[] nums, int target) {
        int s = 0, e= nums.length-1;
        int result = -1;
        while (s<e){
            int m = s + e-s/2;
            if(nums[m]>target){
                e = m-1;
            } else if (nums[m] < target){
                s = m+1;
            } else {
                result = m;
                e = m-1;
            }
        }
        return result;
    }

    @Override
    public int findLastOccurrence(int[] nums, int target) {
        int s = 0, e= nums.length-1;
        int result = -1;
        while (s<e){
            int m = s + e-s/2;
            if(nums[m]>target){
                e = m-1;
            } else if (nums[m] < target){
                s = m+1;
            } else {
                result = m;
                s = m+1;
            }
        }
        return result;
    }

    @Override
    public int countTargetOccurrence(int[] nums, int target) {
        return (findLastOccurrence(nums,target) - findFirstOccurrence(nums,target))+1;
    }

    @Override
    public int insertionPositionTargetElement(int[] nums, int target) {
        int low = 0, high = nums.length-1;
        while (low < high){
            int mid = low + high - low / 2;
            if(nums[mid] == target) return mid;
            if(nums[mid] > target) high = mid-1;
            else low = mid +1;
        }
        return low;
    }

    @Override
    public int findTargetInRotatedSorted(int[] nums, int target) {
        int low =0, high=nums.length-1;
        while (low <= high){
            int mid = low + high - low / 2;
            if(nums[mid] == target) return mid;
            if(nums[low] <= nums[mid]){
                if(nums[low] <= target && target < nums[mid]) high = mid-1;
                else low = mid +1;
            } else{
                if(nums[mid] < target && target < nums[high]) low = mid + 1;
                else high = mid -1;
            }
        }
        return -1;
    }

    @Override
    public int findPivotInRotatedSorted(int[] nums) {
        int s = 0,e=nums.length-1;
        while (s<e){
            int m = s + e-s/2;
            int n = (m+1)%nums.length;
            int p = (m+n-1)%nums.length;
            if(nums[p] >= nums[m] && nums[n] >= nums[m]) return m;
            else if(nums[m]> nums[s]) s=m+1;
            else e=m-1;
        }
        return 0;
    }

    @Override
    public boolean findTargetInRotatedSortedII(int[] nums, int target) {
        int low =0, high=nums.length-1;
        while (low <= high){
            int mid = (high + low)/ 2;
            if(nums[mid] == target) return true;
            if (nums[low] == nums[mid] && nums[mid] == nums[high]) {
                low = low + 1;
                high = high - 1;
                continue;
            }
            if(nums[low] <= nums[mid]){
                if(nums[low] <= target && target < nums[mid]) high = mid-1;
                else low = mid +1;
            } else{
                if(nums[mid] <= target && target <= nums[high]) low = mid + 1;
                else high = mid -1;
            }
        }
        return false;
    }

    @Override
    public int singleNonDuplicate(int[] nums) {
        int start = 1, end = nums.length - 2, n = nums.length - 1;
        if (nums.length == 1) return nums[0];
        if (nums[0] != nums[1]) return nums[0];
        if (nums[n] != nums[n - 1]) return nums[n - 1];
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] != nums[mid - 1] && nums[mid] != nums[mid + 1]) return nums[mid];
            //left half
            if ((mid % 2 == 0 && nums[mid] == nums[mid + 1]) || (mid % 2 == 1 && nums[mid] == nums[mid - 1])) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    @Override
    public int findKthPositive(int[] arr, int k) {
        for (int i=0; i<arr.length-1;i++){
            if(arr[i]<=k) k++;
            else break;
        }
        return k;
    }

    @Override
    public int findMaximumInRotatedSorted(int[] arr) {
        int start=0,end=arr.length-1, n = arr.length-1;
        while (start<=end){
            int mid = start + (end - start)/2;
            int prev = (mid + n-1)%n;
            int next = (mid+1)%n;
            if(mid<end  && arr[mid]>=arr[next]){
                return arr[mid];
            }
            if(mid > start && arr[mid] < arr[mid -1]) return arr[mid-1];
            if(arr[mid] >= arr[start]) start = mid+1;
            else end = mid-1;
        }
        return -1;
    }

    @Override
    public int findPeakElement(int[] nums) {
        int start=1, end=nums.length-2,n=nums.length;
        if (n == 1) return 0;
        if (nums[0] > nums[1]) return 0;
        if (nums[n-1] > nums[n - 2]) return n-1;
        while (start<=end){
            int mid = start + ((end - start)/2);
            if(nums[mid] > nums[mid-1] && nums[mid] > nums[mid+1] ) return mid;
            if(nums[mid] > nums[mid-1]) start = mid+1;
            else end = mid -1;
        }
        return -1;
    }

    @Override
    public int minEatingSpeed(int[] piles, int h) {
        int maxEleInPiles = 0;
        int result=Integer.MAX_VALUE;
        for(int i=0; i<piles.length;i++){
            maxEleInPiles = Math.max(maxEleInPiles, piles[i]);
        }
        int start = 1,end =maxEleInPiles;
        while (start < end){
            int mid = start + (end - start)/2;
            if(canEatAllBanana(piles,h,mid)){
                end = mid;
            }else{
                start =mid+1;
            }
        }
        return start;
    }

    public boolean canEatAllBanana(int[] piles,int h,int mid){
        int actualHour = 0;
        for(int c : piles){
            actualHour += (c + mid - 1) / mid;
        }
        return actualHour<=h;
    }

    @Override
    public int minDays(int[] bloomDay, int m, int k) {
        int maxbloomDay = Integer.MIN_VALUE;
        int minbloomDay = Integer.MAX_VALUE;
        int result=Integer.MAX_VALUE;
        for(int i=0; i<bloomDay.length;i++){
            maxbloomDay = Math.max(maxbloomDay, bloomDay[i]);
            minbloomDay = Math.min(minbloomDay, bloomDay[i]);
        }
        int start = minbloomDay,end =maxbloomDay;
        if(m*k > bloomDay.length) return -1;
        while (start <= end){
            int mid = start + (end - start)/2;
            if(possible(bloomDay,mid,m,k)){
                end = mid-1;
            }else{
                start =mid+1;
            }
        }
        return start;
    }

    public boolean possible(int[] bloomDay,int day,int m,int k){
        int count = 0;
        int noOfB = 0;
        for(int c : bloomDay){
            if(c<=day)
                count++;
            else {
                noOfB += (count / k);
                count = 0;
            }
        }
        noOfB += count/k;
        return noOfB>=m?true:false;
    }

    public boolean isIsomorphic(String s, String t) {
        Map<Character,Integer> mp = new HashMap<>();
        Map<Character,Integer> mp2 = new HashMap<>();
        for(int i=0; i<s.length();i++){
            if(mp.containsKey( s.charAt(i))){
                mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
            }
            else{
                mp.put(s.charAt(i),0);
            }
        }
        for(int i=0; i<t.length();i++){
            if(mp2.containsKey( t.charAt(i))){
                mp2.put(t.charAt(i),mp2.getOrDefault(t.charAt(i),0)+1);
            }
            else{
                mp2.put(t.charAt(i),0);
            }
        }
        return mp.size() == mp2.size()?true:false;
    }

    @Override
    public int smallestDivisor(int[] nums, int threshold) {
        int left = 1, right = 1000000;
        while(left < right){
            int mid = (left + right)/2;
            int sum=0;
            for(int i : nums){
                sum += (i + mid -1)/mid;
            }
            if(sum <= threshold)
                right = mid;
            else
                left = mid+1;
        }
        return left;
    }
}
