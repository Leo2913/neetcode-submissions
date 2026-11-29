class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();
        backtracking(nums, new ArrayList<>());
        return res;
    }

    private void backtracking(int[] nums, List<Integer> cur){
        if(cur.size() == nums.length){
            res.add(new ArrayList<>(cur));
            return;
        }
        for(int i = 0; i < nums.length; i++){
            if(cur.contains(nums[i])){
                continue;
            }
            cur.add(nums[i]);
            backtracking(nums, cur);
            cur.remove(cur.size() - 1);
        }

    }
}
