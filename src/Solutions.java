import java.util.*;

public class Solutions {

    /** Two Sum: return indices of two numbers that add up to target. O(n) time, O(n) space. */
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) return new int[]{seen.get(need), i};
            seen.put(nums[i], i);
        }
        return new int[]{};
    }

    /** Maximum subarray sum (Kadane's algorithm). O(n) time, O(1) space. */
    public static int maxSubArray(int[] nums) {
        int best = nums[0], current = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    /** Binary search on a sorted array. Returns index or -1. O(log n). */
    public static int binarySearch(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    /** Valid palindrome ignoring case and non-alphanumeric characters. O(n). */
    public static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) i++;
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) j--;
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) return false;
            i++; j--;
        }
        return true;
    }

    /** Merge overlapping intervals. O(n log n). */
    public static int[][] mergeIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] in : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < in[0]) {
                merged.add(new int[]{in[0], in[1]});
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], in[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }

    /** Move all zeroes to the end, keeping order. O(n), in place. */
    public static void moveZeroes(int[] nums) {
        int insert = 0;
        for (int n : nums) if (n != 0) nums[insert++] = n;
        while (insert < nums.length) nums[insert++] = 0;
    }
}
