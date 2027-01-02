import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1: Two Sum
 * https://leetcode.com/problems/two-sum/
 *
 * Approach: Store each previously visited value and its index in a HashMap.
 * Check for the complement before insertion to avoid using an index twice.
 * Time: O(n) expected. Auxiliary space: O(n).
 * Edge cases: duplicates (e.g. [3, 3], target 6), negative values.
 */
class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{};
    }
}
