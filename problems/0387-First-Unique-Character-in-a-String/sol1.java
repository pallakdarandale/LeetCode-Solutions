// ==========================================================
// 387. First Unique Character in a String
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 7 ms (Beats 68%)
// Memory     : 46.4 MB (Beats 81%)
// Link       : https://leetcode.com/problems/first-unique-character-in-a-string/
// ==========================================================

class Solution {
    public int firstUniqChar(String s) {

        /*for(int i=0;i<s.length();i++)
        {
            int count=0;
            for(int j=0;j<s.length();j++)
            {
                if(s.charAt(i)==s.charAt(j))
                {
                    count++;
                }
            }
            if(count==1)
            {
                return i;
            }

        }
        return -1;*/

        int freq[]=new int[26];

        for(int i=0;i<s.length();i++)
        {
            freq[s.charAt(i)-'a']++;
        }

        for(int i=0;i<s.length();i++)
        {
            
            if(freq[s.charAt(i)-'a']==1)
            {
                return i;
            }
        }
        return -1;
    }
}