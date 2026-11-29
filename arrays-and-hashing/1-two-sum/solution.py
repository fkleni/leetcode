from typing import List

class Solution:
    # Time: O(n), Space: O(n)
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        seen = {}                          # empty dict: {number: index}

        for i, num in enumerate(nums):     # i = index, num = value at that index
            missing = target - num         # the number we need to reach target

            if missing in seen:            # have we seen it before?
                return [seen[missing], i]  # seen[missing] = its index

            seen[num] = i                  # remember this number and its index

        return []