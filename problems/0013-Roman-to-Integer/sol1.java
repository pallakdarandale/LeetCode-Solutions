// ==========================================================
// 13. Roman to Integer
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 6 ms (Beats 70%)
// Memory     : 46 MB (Beats 52%)
// Link       : https://leetcode.com/problems/roman-to-integer/
// ==========================================================

class Solution {
    public int romanToInt(String s) {
        int ans=0;

        for(int i=0;i<s.length();i++)
        {
            int curr=0;
            int next=0;
            char ch=s.charAt(i);

            if(ch=='I')
            {
                curr=1;
            }
            else if(ch=='V')
            {
                curr=5;
            }
            else if(ch=='X')
            {
                curr=10;
            }
            else if(ch=='L')
            {
                curr=50;
            }
            else if(ch=='C')
            {
                curr=100;
            }
            else if(ch=='D')
            {
                curr=500;
            }
            else if(ch=='M')
            {
                curr=1000;
            }

            if(i+1<s.length())
            {
                char nh=s.charAt(i+1);
                
                if(nh=='I')
            {
                next=1;
            }
            else if(nh=='V')
            {
                next=5;
            }
            else if(nh=='X')
            {
                next=10;
            }
            else if(nh=='L')
            {
                next=50;
            }
            else if(nh=='C')
            {
                next=100;
            }
            else if(nh=='D')
            {
                next=500;
            }
            else if(nh=='M')
            {
                next=1000;
            }
            }

            if(curr<next)
            {
                ans=ans-curr;
            }
            else if(curr>=next)
            {
                ans=ans+curr;

            }
        }

        return ans;

        
    }
}