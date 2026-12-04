from collections import Counter

class Solution:
    # Approach 1: Counter (built-in letter counter)
    # Time: O(n), Space: O(1) for lowercase letters, O(k) for k distinct chars
    def isAnagram(self, s: str, t: str) -> bool:
        return Counter(s) == Counter(t)   # {'a': 3, 'n': 1, ...} == {...}

    # Approach 2: Sorting
    # Time: O(n log n), Space: O(n)
    def isAnagramSort(self, s: str, t: str) -> bool:
        return sorted(s) == sorted(t)     # sorted() turns a string into a sorted list

    # Approach 3: Manual dict (same idea as the Java HashMap)
    # Time: O(n), Space: O(k)
    def isAnagramDict(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False

        count = {}
        for c in s:
            count[c] = count.get(c, 0) + 1   # same as getOrDefault(c, 0) + 1

        for c in t:
            if count.get(c, 0) == 0:         # missing or used up
                return False
            count[c] -= 1                    # use one occurrence

        return True