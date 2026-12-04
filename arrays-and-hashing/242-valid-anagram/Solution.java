import java.util.Arrays;
import java.util.HashMap;

class Solution {

    // Approach 1: Sorting
    // Anagrams become identical strings after sorting.
    // Time: O(n log n), Space: O(n)
    public boolean isAnagramSort(String s, String t) {
        if (s.length() != t.length()) return false;
        char[] a = s.toCharArray();
        char[] b = t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    // Approach 2: HashMap letter counter
    // Count letters of s, then subtract letters of t.
    // Time: O(n), Space: O(k) where k = distinct characters
    public boolean isAnagramMap(String s, String t) {
        if (s.length() != t.length()) return false;

        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (!map.containsKey(c) || map.get(c) == 0) return false;
            map.put(c, map.get(c) - 1);
        }
        return true;
    }

    // Approach 3: int[26] counter (best for lowercase a-z)
    // Time: O(n), Space: O(1)
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int n : count) {
            if (n != 0) return false;
        }
        return true;
    }
}