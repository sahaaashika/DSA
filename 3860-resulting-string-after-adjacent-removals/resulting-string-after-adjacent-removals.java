class Solution {
    public String resultingString(String s) {
        int i=0;
        StringBuilder sb= new StringBuilder(s);
        while(i>=0 && i<sb.length()-1){
            char c1=sb.charAt(i);
            char c2=sb.charAt(i+1);
            if(Math.abs(c1-c2)==1 || Math.abs(c1 - c2) == 25){
            sb.delete(i,i+2);
            if(i!=0)
            i--;
        }
        else
            i++;
        }
            return sb.toString();
    }
}