// ==========================================================
// 151. Reverse Words in a String
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 7 ms (Beats 74%)
// Memory     : 44.2 MB (Beats 39%)
// Link       : https://leetcode.com/problems/reverse-words-in-a-string/
// ==========================================================

class Solution {
    public String reverseWords(String s) {

        String words[]=s.trim().split("\\s+");

        StringBuilder sb=new StringBuilder();

        for(int i=words.length-1;i>=0;i--)
        {
            if(i==0)
            {
                sb.append(words[i]);
            }
            else
            {
                sb.append(words[i]+" ");
            }
            
        }

        return sb.toString();
        
    }
}