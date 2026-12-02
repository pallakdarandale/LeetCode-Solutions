// ==========================================================
// 58. Length of Last Word
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 26%)
// Memory     : 42.8 MB (Beats 38%)
// Link       : https://leetcode.com/problems/length-of-last-word/
// ==========================================================

class Solution {
    public int lengthOfLastWord(String s) {

        String words[]=s.split(" ");

        String eg=words[words.length-1];

        return eg.length();
        
    }
}