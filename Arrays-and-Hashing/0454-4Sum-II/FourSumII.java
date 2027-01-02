import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 454: 4Sum II
 * https://leetcode.com/problems/4sum-ii/
 *
 * Approach: Count sums from the first two arrays, then look up the
 * negated sums from the other two arrays. Frequencies count all index tuples.
 * Expected time: O(n^2). Auxiliary space: O(n^2) in the worst case.
 * Edge cases: repeated pair sums, negative numbers, and no matching tuple.
 */
class FourSumII {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Integer, Integer> sumFreq = new HashMap<>();

        for (int a : nums1) {
            for (int b : nums2) {
                int sum = a + b;
                sumFreq.put(sum, sumFreq.getOrDefault(sum, 0) + 1);
            }
        }

        int count = 0;
        for (int c : nums3) {
            for (int d : nums4) {
                int target = -(c + d);
                count += sumFreq.getOrDefault(target, 0);
            }
        }

        return count;
    }
}
