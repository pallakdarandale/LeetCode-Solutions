// ==========================================================
// 344. Reverse String
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 78%)
// Memory     : 47.8 MB (Beats 67%)
// Link       : https://leetcode.com/problems/reverse-string/
// ==========================================================

class Solution {
    public void reverseString(char[] s) {

        int i=0;
        int j=s.length-1;

        while(i<j)
        {
            
                char ch=s[i];
                s[i]=s[j];
                s[j]=ch;
            
            i++;
            j--;
        }
    }
}