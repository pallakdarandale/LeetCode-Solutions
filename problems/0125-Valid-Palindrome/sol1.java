// ==========================================================
// 125. Valid Palindrome
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 3 ms (Beats 85%)
// Memory     : 43.9 MB (Beats 72%)
// Link       : https://leetcode.com/problems/valid-palindrome/
// ==========================================================

class Solution {
    public boolean isPalindrome(String s) {
        Boolean ans=true;

        int i=0;
        int j=s.length()-1;

        while(i<j)
        {
            
            if((Character.isLetterOrDigit(s.charAt(i))) && Character.isLetterOrDigit(s.charAt(j)))
            {
                if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j)))
                {
                    ans=false;
                    break;
                }
                i++;
                j--;
            }
            else if(!Character.isLetterOrDigit(s.charAt(i)))
            {
                i++;
            }
            else if(!Character.isLetterOrDigit(s.charAt(j)))
            {
                j--;
            }

            
        }

        return ans;
        
    }
}