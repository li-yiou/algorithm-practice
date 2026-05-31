import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    // My solution
    // Time complexity: O(n^2)
    // Space complexity: O(1)
    public List<List<String>> groupAnagrams(String[] strs) {
        List<int[]> counts = new ArrayList<>();
        for (int i = 0; i < strs.length; i++) {
            int[] count = new int[26];
            String s = strs[i];
            for (int j = 0; j < s.length() ; j++) {
                count[s.charAt(j) - 'a']++;
            }
            counts.add(count);
        }

        List<List<String>> anagrams = new ArrayList<>();
        boolean[] used = new boolean[strs.length];
        for (int i = 0; i < counts.size(); i++) {
            if (used[i]) {
                continue;
            }

            List<String> anagram = new ArrayList<>();
            anagram.add(strs[i]);
            used[i] = true;
            for (int j = i + 1; j < counts.size(); j++) {
                if (Arrays.equals(counts.get(i), counts.get(j))) {
                    anagram.add(strs[j]);
                    used[j] = true;
                }
            }
            anagrams.add(anagram);
        }

        return anagrams;
    }
}