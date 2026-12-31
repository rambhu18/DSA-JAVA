/**
 * LeetCode 169: Majority Element
 * https://leetcode.com/problems/majority-element/
 *
 * Approach: Boyer-Moore voting; cancel pairs of different elements.
 * The majority element is guaranteed to occur more than n/2 times.
 * Time: O(n); auxiliary space: O(1).
 */
public class MajorityElement {
    public static int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        return candidate;
    }
}
