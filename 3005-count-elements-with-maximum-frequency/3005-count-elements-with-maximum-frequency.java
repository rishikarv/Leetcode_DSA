class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap <Integer,Integer> hash = new HashMap<>();
        int count =0 ;
        for(int num:nums){
            hash.put(num,hash.getOrDefault(num,0)+1);
        }
        int max =0;
        for(int n :hash.values()){
           max = Math.max(max,n);
        }
        for(int freq :hash.values()){
            if(freq==max){
                count+=freq;
            }
        }
        return count;
    }
}