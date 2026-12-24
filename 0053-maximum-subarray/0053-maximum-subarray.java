class Solution {
    public int maxSubArray(int[] nums) {
      int cursum = nums[0];
      int maxsum =nums[0];
      for(int i=1;i<nums.length;i++){
        int temp1 = cursum +nums[i];
        int temp2 = nums[i];
        cursum = Math.max(temp1,temp2);
        maxsum = Math.max(cursum,maxsum);
    }
    return maxsum;
}
}