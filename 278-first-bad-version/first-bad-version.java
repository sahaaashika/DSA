/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=1,r=n,ver=0;
        while(l<=r){
            int mid = l + (r - l) / 2;
            if(isBadVersion(mid)){
                ver=mid;
                r=mid-1;
            }
            else
                l=mid+1;
        }
        return ver;
    }
}