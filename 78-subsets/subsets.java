class Solution {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> ans = new ArrayList();
        helper(ans, new ArrayList(), 0, arr);
        return ans;
    }

    void helper(List<List<Integer>> ans, List<Integer> curr, int i, int[] arr) {
        if (i == arr.length) {
            ans.add(new ArrayList(curr));
            return;
        }
        curr.add(arr[i]);
        helper(ans,curr,i+1,arr);
        curr.remove(curr.size()-1);
        helper(ans,curr,i+1,arr);
    }
}