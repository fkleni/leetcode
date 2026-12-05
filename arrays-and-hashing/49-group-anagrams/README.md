# 49. Group Anagrams

**Difficulty:** Medium | **Topics:** Array, Hash Table, String, Sorting

## Problem (summary)
Given an array of strings, group the anagrams together. The order of groups and of words inside a group does not matter.

## Approaches

| Approach | Time | Space |
|----------|------|-------|
| Sorted word as HashMap key | O(n · k log k) | O(n · k) |
| Letter-count array as HashMap key | O(n · k) | O(n · k) |

(n = number of words, k = length of the longest word)

## Notes
- Key idea: find a canonical "id" shared by all anagrams, then group by it with a HashMap<id, List<word>>.
- Sorted word works as the id because anagrams are identical after sorting.
- A `char[]` can't be a HashMap key (arrays use reference equality), so convert it back to a `String`.
- In Python, use a tuple (not a list) of counts as the key, since lists are unhashable.
- Same "group by a canonical form" pattern appears in many other problems.