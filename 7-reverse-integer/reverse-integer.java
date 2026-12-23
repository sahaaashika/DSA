class Solution {
    public int reverse(int x) {
        boolean flag=false;
        if(x<0)
            flag=true;
        x=Math.abs(x);
        int n=0;
        while(x>0){
            if(x/10==0 && n> (Integer.MAX_VALUE-x%10)/10){
                return 0;
            }
            n=n*10+x%10;
            x=x/10;
        }
        return flag? n*-1 : n;
    }
}