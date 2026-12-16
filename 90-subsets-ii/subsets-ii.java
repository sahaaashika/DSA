class Solution {
    public List<List<Integer>> subsetsWithDup(int[] arr) {
        
        Arrays.sort(arr);

        List<List<Integer>> ans = new ArrayList<>();
        Set<List<Integer>> set = new HashSet<>();

        int n = arr.length;

        for(int i = 0; i < Math.pow(2,n); i++) {

            List<Integer> list = new ArrayList<>();

            for(int j = 0; j < n; j++) {

                if((i>>j &1) != 0) {
                    list.add(arr[j]);
                }
            }

            if(set.add(list)) {
                ans.add(list);
            }
        }

        return ans;
    }
}