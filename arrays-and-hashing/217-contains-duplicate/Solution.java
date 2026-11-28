import java.util.Arrays;
import java.util.HashSet;

class Solution {

    // Approach 1: Brute force
    // Time: O(n^2), Space: O(1)
    public boolean containsDuplicateBruteForce(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) return true;
            }
        }
        return false;
    }

    // Approach 2: Sorting
    // Equal values end up next to each other, so only compare neighbors.
    // Time: O(n log n), Space: O(1) (modifies the input array)
    public boolean containsDuplicateSort(int[] nums) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) return true;
        }
        return false;
    }

    // Approach 3: HashSet (best)
    // set.add() returns false if the value is already in the set.
    // Time: O(n), Space: O(n)
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) return true;   // already seen
        }
        return false;
    }
}