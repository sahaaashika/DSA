class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack=new Stack<>();
        if(s.length()==1 || s.charAt(0)==')' || s.charAt(0)=='}' || s.charAt(0)==']')
        return false;
        for (int i=0;i<s.length();i++){
            char x=s.charAt(i);
            if(x=='(' ||x=='{' ||x=='[')
            stack.push(x);
            else{
                if(stack.isEmpty())
                return false;
                if((stack.peek()=='(' && x==')')
                || (stack.peek()=='{' && x=='}')
                ||(stack.peek()=='[' && x==']'))
                stack.pop();
                else
                return false;
            }
        }
        if(stack.isEmpty())
        return true;
        else
        return false;
    }
}