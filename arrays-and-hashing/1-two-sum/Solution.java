import java.util.HashMap;

class Solution {

    // Approach 1: Brute force
    // Try every pair of indices.
    // Time: O(n^2), Space: O(1)
    public int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] {};
    }

    // Approach 2: HashMap (one pass)
    // Key: number, Value: its index. For each number, check whether the
    // complement (target - number) was already seen.
    // Time: O(n), Space: O(n)
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }

            // Put AFTER the check so an element is never paired with itself.
            map.put(nums[i], i);
        }
        return new int[] {};
    }
}