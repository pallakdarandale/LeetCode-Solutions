// ==========================================================
// 14. Longest Common Prefix
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 4 ms (Beats 13%)
// Memory     : 42.8 MB (Beats 60%)
// Link       : https://leetcode.com/problems/longest-common-prefix/
// ==========================================================

class Solution {
    public String longestCommonPrefix(String[] strs) {

        String ans="";

        for(int i=0;i<strs[0].length();i++)
        {
            char ch=strs[0].charAt(i);

            for(int j=1;j<strs.length;j++)
            {
                if(i>=strs[j].length() || ch!=strs[j].charAt(i))
                {
                    return ans;
                }
            }

            ans=ans+ch;
        }
        return ans;
        
    }
}