class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        
        int maxsum = nums[0];
        int minsum =nums[0];
        int curmax=nums[0];
        int curmin=nums[0];
        int res = nums[0];
        int totalsum=nums[0];
        for(int i=1;i<nums.length;i++){
             totalsum+=nums[i];

            curmax = Math.max(curmax+nums[i],nums[i]);
            maxsum=Math.max(curmax,maxsum);

            curmin=Math.min(curmin+nums[i],nums[i]);
            minsum = Math.min(minsum,curmin);
            
        }
        if(maxsum<0)return maxsum;

        res = Math.max(maxsum,totalsum-minsum);
        return res;

    }}