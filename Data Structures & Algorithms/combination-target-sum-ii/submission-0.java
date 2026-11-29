class Solution {
    private List<List<Integer>> res;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        res = new ArrayList<>();
        Arrays.sort(candidates);
        backtracking(candidates, target, 0, new ArrayList<>());
        return res;
    }

    public void backtracking(int[] candidates, int target, int index, List<Integer> cur){
        if(target == 0){
            res.add(new ArrayList<>(cur));
            return;
        }
        for(int i = index; i < candidates.length; i++){
            if(i > index && candidates[i] == candidates[i - 1]){
                continue;
            }
            if(candidates[i] > target){
                break;
            }
            cur.add(candidates[i]);
            backtracking(candidates, target - candidates[i], i + 1, cur);
            cur.remove(cur.size() - 1);
        }
        
    }
}
