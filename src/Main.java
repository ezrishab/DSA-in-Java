import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        assert Arrays.equals(Solutions.twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{0, 1});
        assert Solutions.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6;
        assert Solutions.binarySearch(new int[]{1, 3, 5, 7, 9}, 7) == 3;
        assert Solutions.binarySearch(new int[]{1, 3, 5}, 4) == -1;
        assert Solutions.isPalindrome("A man, a plan, a canal: Panama");
        assert !Solutions.isPalindrome("race a car");
        assert Arrays.deepEquals(
            Solutions.mergeIntervals(new int[][]{{1, 3}, {2, 6}, {8, 10}}),
            new int[][]{{1, 6}, {8, 10}});
        int[] nums = {0, 1, 0, 3, 12};
        Solutions.moveZeroes(nums);
        assert Arrays.equals(nums, new int[]{1, 3, 12, 0, 0});
        assert Solutions.isValidParentheses("()[]{}");
        assert !Solutions.isValidParentheses("(]");
        assert Solutions.maxProfit(new int[]{7, 1, 5, 3, 6, 4}) == 5;
        assert Solutions.maxProfit(new int[]{7, 6, 4, 3, 1}) == 0;
        assert Solutions.lengthOfLongestSubstring("abcabcbb") == 3;
        assert Solutions.lengthOfLongestSubstring("bbbbb") == 1;
        Solutions.ListNode head = new Solutions.ListNode(1);
        head.next = new Solutions.ListNode(2);
        head.next.next = new Solutions.ListNode(3);
        Solutions.ListNode reversed = Solutions.reverseList(head);
        assert reversed.val == 3;
        assert reversed.next.val == 2;
        assert reversed.next.next.val == 1;
        assert reversed.next.next.next == null;
        assert Solutions.reverseList(new Solutions.ListNode(5)).val == 5;
        assert Solutions.reverseList(null) == null;
        assert !Solutions.hasCycle(null);
        assert !Solutions.hasCycle(new Solutions.ListNode(1));
        Solutions.ListNode selfLoop = new Solutions.ListNode(1);
        selfLoop.next = selfLoop;
        assert Solutions.hasCycle(selfLoop);
        Solutions.ListNode cycleHead = new Solutions.ListNode(3);
        cycleHead.next = new Solutions.ListNode(2);
        cycleHead.next.next = new Solutions.ListNode(0);
        cycleHead.next.next.next = new Solutions.ListNode(-4);
        cycleHead.next.next.next.next = cycleHead.next;
        assert Solutions.hasCycle(cycleHead);
        Solutions.ListNode acyclic = new Solutions.ListNode(1);
        acyclic.next = new Solutions.ListNode(2);
        acyclic.next.next = new Solutions.ListNode(3);
        acyclic.next.next.next = new Solutions.ListNode(4);
        assert !Solutions.hasCycle(acyclic);
        assert Solutions.majorityElement(new int[]{3, 2, 3}) == 3;
        assert Solutions.majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}) == 2;
        assert Solutions.majorityElement(new int[]{1}) == 1;
        assert Solutions.majorityElement(new int[]{5, 5, 5, 1, 2}) == 5;
        assert Solutions.singleNumber(new int[]{2, 2, 1}) == 1;
        assert Solutions.singleNumber(new int[]{4, 1, 2, 1, 2}) == 4;
        assert Solutions.singleNumber(new int[]{1}) == 1;
        assert Solutions.singleNumber(new int[]{-3, 5, -3}) == 5;
        assert Solutions.climbStairs(1) == 1;
        assert Solutions.climbStairs(2) == 2;
        assert Solutions.climbStairs(3) == 3;
        assert Solutions.climbStairs(5) == 8;
        assert Solutions.climbStairs(10) == 89;
        assert Solutions.firstUniqChar("leetcode") == 0;
        assert Solutions.firstUniqChar("loveleetcode") == 2;
        assert Solutions.firstUniqChar("aabb") == -1;
        assert Solutions.firstUniqChar("z") == 0;
        assert Solutions.containsDuplicate(new int[]{1, 2, 3, 1});
        assert !Solutions.containsDuplicate(new int[]{1, 2, 3, 4});
        assert Solutions.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2});
        assert !Solutions.containsDuplicate(new int[]{});
        assert Solutions.isAnagram("anagram", "nagaram");
        assert !Solutions.isAnagram("rat", "car");
        assert Solutions.isAnagram("listen", "silent");
        assert !Solutions.isAnagram("aacc", "ccac");
        assert Solutions.isAnagram("", "");
        System.out.println("All DSA tests passed.");
    }
}
