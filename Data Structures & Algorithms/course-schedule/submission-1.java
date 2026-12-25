class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] state = new int[numCourses];
        for(int i = 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }
        for(int[] cur : prerequisites){
            graph.get(cur[0]).add(cur[1]);
        }
        for(int i = 0; i < numCourses; i++){
            if(state[i] == 0){
                if(hasCycle(state, i, graph)){
                    return false;
                }
            }
        }
        return true;

    }

    private boolean hasCycle(int[] state, int curr, List<List<Integer>> graph){
        if(state[curr] == 1){
            return true;
        }else if(state[curr] == 2){
            return false;
        }
        state[curr] = 1;
        for(int nei : graph.get(curr)){
            if(hasCycle(state, nei, graph)){
                return true;
            }
        }
        state[curr] = 2;
        return false;
    }
}
