# 1. Two Sum

**Difficulty:** Easy | **Topics:** Array, Hash Table

## Problem (summary)
Given an integer array `nums` and an integer `target`, return the indices of the two numbers that add up to `target`. Exactly one solution exists and the same element cannot be used twice.

## Approaches

| Approach | Time | Space |
|----------|------|-------|
| Brute force (check all pairs) | O(n²) | O(1) |
| HashMap, one pass (chosen) | O(n) | O(n) |

## Notes
- Key idea: for each number, the number I need is `target - num` (the complement).
- Brute force searches for the complement by scanning the array. A HashMap lets me look it up in O(1).
- The map stores `number -> index`, because the problem asks for indices, not values.
- Check the map first, then insert the current number, so an element is never used twice.