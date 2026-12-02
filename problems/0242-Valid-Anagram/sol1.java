// ==========================================================
// 242. Valid Anagram
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 68%)
// Memory     : 45.9 MB (Beats 43%)
// Link       : https://leetcode.com/problems/valid-anagram/
// ==========================================================

class Solution {
    public boolean isAnagram(String s, String t) {

        char srr[]=s.toCharArray();
        char trr[]=t.toCharArray();

        Boolean ans=true;

        Arrays.sort(srr);
        Arrays.sort(trr);

        if(s.length()!=t.length())
        {
            return false;
        }
        else
        {
            for(int i=0;i<s.length();i++)
            {
                if(srr[i]!=trr[i])
                {
                    ans=false;
                    break;
                }
            }
            
        }

        return ans;

        

        


        //METHOD-02 

        /*HashMap<Character,Integer>smap=new HashMap<>();
        HashMap<Character,Integer>tmap=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            if(smap.containsKey(s.charAt(i)))
            {
                smap.put(s.charAt(i),smap.get(s.charAt(i))+1);
            }
            else
            {
                smap.put(s.charAt(i),1);
            }
        }
        for(int j=0;j<t.length();j++)
        {
            if(tmap.containsKey(t.charAt(j)))
            {
                tmap.put(t.charAt(j),tmap.get(t.charAt(j))+1);
            }
            else
            {
                tmap.put(t.charAt(j),1);
            }
        }

        return smap.equals(tmap);*/
        
        
    }
}