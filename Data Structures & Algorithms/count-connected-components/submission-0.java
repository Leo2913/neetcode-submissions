class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        int res = 0;
        Set<Integer> visited = new HashSet<>();
        for(int i = 0; i < n; i++){
            int cur = visited.size();
            if(cur != n){
                dfs(i, graph, visited);
                if(cur != visited.size()){
                    res++;
                }
            }
        }
        return res;
    }

    private void dfs(int node, List<List<Integer>> graph, Set<Integer> visited){
        if(visited.contains(node)){
            return;
        }
        visited.add(node);
        for(int nei : graph.get(node)){
            dfs(nei, graph, visited);
        }
    }
}
