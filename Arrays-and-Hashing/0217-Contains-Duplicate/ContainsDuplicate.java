import java.util.HashSet;

/**
 * LeetCode 217: Contains Duplicate
 * https://leetcode.com/problems/contains-duplicate/
 *
 * Approach: track previously visited elements in a HashSet.
 * If add() returns false, that element is already present.
 * Expected time: O(n); auxiliary space: O(n).
 */
public class ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 4};
        System.out.println(containsDuplicate(arr));
    }
}
