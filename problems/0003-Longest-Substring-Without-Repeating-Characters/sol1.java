// ==========================================================
// 3. Longest Substring Without Repeating Characters
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 67 ms (Beats 44%)
// Memory     : 47.4 MB (Beats 58%)
// Link       : https://leetcode.com/problems/longest-substring-without-repeating-characters/
// ==========================================================


class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int max = 0;

        HashSet<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {

            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));

            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}
