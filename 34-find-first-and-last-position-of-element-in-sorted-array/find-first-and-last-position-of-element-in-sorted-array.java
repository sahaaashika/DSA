class Solution {
    public static int MaxIndx(int[] arr, int k) {
        int n=arr.length,l=0 ,r=n-1,max=-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(arr[mid]==k){
                max=mid;
                l=mid+1;
            }
            else if(arr[mid]<k){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return max;
    }
    public static int MinIndx(int[] arr, int k) {
        int n=arr.length,l=0 ,r=n-1,min=-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(arr[mid]==k){
                min=mid;
                r=mid-1;
            }
            else if(arr[mid]<k){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return min;
    }
    public int[] searchRange(int[] arr, int k) {
        int min=MinIndx(arr, k);
        int max=MaxIndx(arr, k);
        return new int[] {min,max};
    }
}