from typing import List

class Solution:
    # Approach 1: Set with early exit
    # Time: O(n), Space: O(n)
    def containsDuplicate(self, nums: List[int]) -> bool:
        seen = set()
        for num in nums:
            if num in seen:
                return True        # stop as soon as a duplicate is found
            seen.add(num)
        return False

    # Approach 2: One-liner
    # A set removes duplicates, so if the set is smaller than the list,
    # at least one value appeared more than once.
    # Time: O(n), Space: O(n)
    # Note: always processes the whole array (no early exit).
    def containsDuplicateOneLiner(self, nums: List[int]) -> bool:
        return len(nums) != len(set(nums))