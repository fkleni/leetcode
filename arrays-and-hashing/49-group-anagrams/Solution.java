import java.util.*;

class Solution {

    // Approach 1: Sorted word as key
    // Anagrams become identical after sorting, so the sorted word is a group id.
    // Time: O(n * k log k), Space: O(n * k)
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);   // char[] can't be a key (reference equality)

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }

    // Approach 2: Letter counts as key
    // Time: O(n * k), Space: O(n * k)
    public List<List<String>> groupAnagramsCount(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for (int n : count) {
                sb.append(n).append('#');   // separator avoids ambiguous keys
            }
            map.computeIfAbsent(sb.toString(), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}