class Solution {
    public long minimumSteps(String s) {
        long swap =0;
        long blackball =0;
        for(int i=0;i<s.length();i++){
            char sb = s.charAt(i);
            if(sb=='1'){
                blackball++;
            }
            else{
                swap+=blackball;
            }
        }
        return swap;
    }
}