class Solution {
    public boolean judgeCircle(String moves) {
       int l=0;
       int u=0;
       for(int i=0;i<moves.length();i++){
            char ch = moves.charAt(i);
            if(ch=='L') l--;
            else if(ch=='R') l++;
            else if(ch=='U') u++;
            else{
                u--;
            }
       }
       return l==0 && u==0;

        
    }
}