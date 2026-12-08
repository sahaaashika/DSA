class Solution {
    public int[] twoSum(int[] arr, int target) {
        HashMap <Integer,Integer> map= new HashMap<>();
        int [] ans= new int[2];
        for(int i=0;i<arr.length;i++){
            int x= target-arr[i];
            if(map.containsKey(x)){
                ans[0]=i;
                ans[1]=map.get(x);
            }
            map.put(arr[i],i);
        }
        return ans;
    }
}