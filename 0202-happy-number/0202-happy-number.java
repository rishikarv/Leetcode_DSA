class Solution {
    static int sqSum(int num){
        int sum=0;
        while(num>0){
            int temp = num%10;
         sum = sum + temp*temp;
           num=num/10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
     int slow =n;
     int fast = n;    
     while(fast!=1){
        slow=sqSum(slow);
        fast= sqSum(fast);
        fast = sqSum(fast);
        if(fast==slow && slow!=1){
            return false;
        }
     }
     return true;
    }
}