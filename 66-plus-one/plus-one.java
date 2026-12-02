class Solution {
    public int[] plusOne(int[] arr) {
        int n=arr.length,sum=0;
        List<Integer> l= new ArrayList<>();
        for(int i=n-1;i>=0;i--){
            if(i==n-1 ||sum!=0){
            System.out.print(arr[i]);
            sum=arr[i]+1;
            l.add(sum%10);
            sum=sum/10;
        }
        else
        l.add(arr[i]);
    }
    if(sum!=0){
    l.add(sum);
    int[] ans=new int[n+1];
    for(int i=0;i<=n;i++){
        ans[i]=l.get(n-i);
    }
    return ans;
    }
    else{
        for(int i=0;i<n;i++){
        arr[i]=l.get(n-i-1);
    }
    }
    return arr;
    }
}