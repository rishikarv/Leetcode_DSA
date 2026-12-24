class Solution {
    public int maxProduct(int[] nums) {
        int maxend = nums[0];
        int minend = nums[0];
        int res = nums[0];
        for(int i=1;i<nums.length;i++){
            int t1 = nums[i];
            int t2 = minend*nums[i];
            int t3 = maxend*nums[i];
            maxend = Math.max(t1,Math.max(t2,t3));
            minend  = Math.min(t1,Math.min(t2,t3));

            res = Math.max(res,Math.max(maxend,minend));

        }
        return res;
    }
}