class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] arr) {
        HashMap <Integer, Integer> map= new HashMap<>();
        int top=1;
        for(int i=0;i<arr.length;i++){
            top=i+1;
            while(top<arr.length && arr[top]<arr[i]){
                top++;
            }
            if(top>=arr.length){
                map.put(arr[i],-1);

            }
            else{
                map.put(arr[i],arr[top++]);

            }
        }
        for(int i=0;i<nums1.length;i++){
                nums1[i]=map.getOrDefault(nums1[i],-1);
            
        }
        return nums1;
    }
}