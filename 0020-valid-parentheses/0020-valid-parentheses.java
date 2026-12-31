class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        
        for(int i=0;i<s.length();i++){
            if(stack.isEmpty()){
                stack.push(s.charAt(i));
                continue;
            }
            if(stack.peek()=='('&& s.charAt(i)==')'){
                stack.pop();
                
            }
            else if (stack.peek()=='[' && s.charAt(i)==']'){
                stack.pop();
                
            }
            else if(stack.peek()=='{'&& s.charAt(i)=='}'){
                stack.pop();
               
            }
            else{
                stack.push(s.charAt(i));
            }
        }
        return stack.isEmpty();
    }
}