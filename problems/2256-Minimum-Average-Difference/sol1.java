// ==========================================================
// 2256. Minimum Average Difference
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 92%)
// Memory     : 92.4 MB (Beats 43%)
// Link       : https://leetcode.com/problems/minimum-average-difference/
// ==========================================================

class Solution {
    public int minimumAverageDifference(int[] nums) {

        //using prefix sum..jab jab index age badte rahega tab tab wo index ki val prefix sum me add ho jayegi..which is equivalent to leftsum..then for right sum..just do total sum-left sum..then compare krlo for min..

        long leftSum=0;
        long totalSum=0;
        int len=nums.length;
        long min=Long.MAX_VALUE;
        int ans=0;

        for(int i=0;i<len;i++)
        {
            totalSum+=nums[i];
        }

        for(int i=0;i<len;i++)
        {
            leftSum+=nums[i];

            long leftAvg=leftSum/(i+1);

            long rightAvg=0;

            if(i!=len-1)
            {
                rightAvg=(totalSum-leftSum)/(len-(i+1));
            }

            long minDiff=Math.abs(leftAvg-rightAvg);

            if(minDiff<min)
            {
                min=minDiff;
                ans=i;
            }
        }

        return ans;
    }
}