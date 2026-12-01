class Solution {
    private List<List<Integer>> res;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        res = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, new ArrayList<>(), nums);
        return res;
    }

    private void backtrack(int index, List<Integer> subset, int[] nums){
        res.add(new ArrayList<>(subset));
        for(int i = index; i < nums.length; i++){
            if(i > index && nums[i] == nums[i - 1]){
                continue;
            }
            subset.add(nums[i]);
            backtrack(i + 1, subset, nums);
            subset.remove(subset.size() - 1);
        }
    }


}
