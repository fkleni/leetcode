# 217. Contains Duplicate

**Difficulty:** Easy | **Topics:** Array, Hash Set

## Problem (summary)
Given an integer array `nums`, return `true` if any value appears at least twice, otherwise `false`.

## Approaches

| Approach | Time | Space |
|----------|------|-------|
| Brute force (compare all pairs) | O(n²) | O(1) |
| Sort, then compare neighbors | O(n log n) | O(1) |
| HashSet (chosen) | O(n) | O(n) |

## Notes
- Brute force times out for n up to 10⁵.
- After sorting, duplicates are adjacent, so one pass over neighbors is enough.
- `HashSet.add()` returns `false` when the element already exists, which doubles as the duplicate check.
- Trade-off: HashSet is fastest but uses extra memory; sorting saves memory but mutates the input.