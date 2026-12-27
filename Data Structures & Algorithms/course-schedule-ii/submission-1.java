class Solution {
    private List<Integer> output = new ArrayList<>();
    private List<List<Integer>> adj;
    private int[] indegree;
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        indegree = new int[numCourses];
        adj = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] pre : prerequisites){
            indegree[pre[0]]++;
            adj.get(pre[1]).add(pre[0]);
        }
        for(int i = 0; i < numCourses; i++){
            if(indegree[i] == 0){
                dfs(i);
            }
        }
        if(output.size() != numCourses){
            return new int[0];
        }
        int[] res = new int[numCourses];
        for(int i = 0; i < numCourses; i++){
            res[i] = output.get(i);
        }
        return res;
    }

    private void dfs(int node){
        output.add(node);
        indegree[node]--;
        for(int nei : adj.get(node)){
            indegree[nei]--;
            if(indegree[nei] == 0){
                dfs(nei);
            }
        }
    }
}
