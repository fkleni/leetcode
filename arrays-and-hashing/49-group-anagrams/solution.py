from collections import defaultdict
from typing import List

class Solution:
    # Approach 1: Sorted word as key
    # Time: O(n * k log k), Space: O(n * k)   (n = words, k = longest word)
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        groups = defaultdict(list)          # missing key -> automatically gets []

        for s in strs:
            key = "".join(sorted(s))        # sorted("eat") = ['a','e','t'] -> "aet"
            groups[key].append(s)           # put the word into its group

        return list(groups.values())

    # Approach 2: Letter-count tuple as key
    # Time: O(n * k), Space: O(n * k)
    def groupAnagramsCount(self, strs: List[str]) -> List[List[str]]:
        groups = defaultdict(list)

        for s in strs:
            count = [0] * 26                # 26 zeros
            for c in s:
                count[ord(c) - ord('a')] += 1   # ord('c') = character's number
            groups[tuple(count)].append(s)  # lists can't be keys, tuples can

        return list(groups.values())