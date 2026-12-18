class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> stack=new Stack<>(); 
        int i=0;
        while(i<s.length()){
            char x=s.charAt(i);
            if(stack.isEmpty()){
                stack.push(x);
            }
            else{
                if(stack.peek()==x)
                stack.pop();
                else
                stack.push(x);
            }
            i++;
        }
        String ans="";
        while(!stack.isEmpty()){
            ans=stack.pop()+ans;
        }
        return ans;
    }
}