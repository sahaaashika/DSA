class Solution {
    public int countPrimes(int n) {
        if(n<=1) return 0;
        int[] arr= new int[n-1];
        int count=0;
        for(int i=2;i*i<n;i++){
            if (arr[i - 1] == 0)
            for(int j=i;j*i<n;j++){
                arr[i*j-1]=1;
            }
        }
        for(int i=1;i<n-1;i++){
            if(arr[i]==0){
            count++;
            }
        }
        return count;
    }
}