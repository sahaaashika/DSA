class Solution {
    public int searchInsert(int[] arr, int target) {
         int n= arr.length,l=0,r=n-1,ans;
        if (target<arr[0]) return 0;
        if (target>arr[n-1]) return n;

      while(l<=r){
        int mid=(l+r)/2;
        if(arr[mid]==target)
        return mid;
        else if( arr[mid]<target && arr[mid+1]>target)
        {
            return mid+1;
        }
        if(arr[mid]<target)
        l=mid+1;
        if(arr[mid]>target)
        r=mid-1;
      }
      return 0;
    }
}