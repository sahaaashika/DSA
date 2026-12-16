class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);

        backtrack(0, nums, new ArrayList<>(), ans);

        return ans;
    }

    public void backtrack(int start, int[] nums,
                          List<Integer> list,
                          List<List<Integer>> ans) {

        ans.add(new ArrayList<>(list));

        for(int i = start; i < nums.length; i++) {

            // Skip duplicates at the same recursion level
            if(i > start && nums[i] == nums[i-1])
                continue;

            list.add(nums[i]);

            backtrack(i + 1, nums, list, ans);

            list.remove(list.size() - 1);
        }
    }
}