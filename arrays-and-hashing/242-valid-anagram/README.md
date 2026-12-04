# 242. Valid Anagram

**Difficulty:** Easy | **Topics:** Hash Table, String, Sorting

## Problem (summary)
Given two strings `s` and `t`, return `true` if `t` is an anagram of `s` (same letters, same counts), otherwise `false`.

## Approaches

| Approach | Time | Space |
|----------|------|-------|
| Sort both strings and compare | O(n log n) | O(n) |
| HashMap letter counter | O(n) | O(k) |
| int[26] counter (chosen for Java) | O(n) | O(1) |

## Notes
- Checking only whether letters exist is not enough; counts must match (`"aab"` vs `"abb"`).
- Different lengths can never be anagrams, so check that first.
- `c - 'a'` maps a lowercase letter to an index 0-25.
- Follow-up (Unicode): the int[26] array no longer works, use a HashMap keyed by character.