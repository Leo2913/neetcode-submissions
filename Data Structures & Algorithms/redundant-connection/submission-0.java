class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        int n = edges.length;
        for(int i = 0; i <= n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
            boolean[] visited = new boolean[n + 1];
            if(dfs(u, -1, graph, visited)){
                return edge;
            }
        }
        return new int[0];
    }

    private boolean dfs(int node, int parent, List<List<Integer>> graph, boolean[] visited){
        if(visited[node]){
            return true;
        }
        visited[node] = true;
        for(int nei : graph.get(node)){
            if(nei == parent){
                continue;
            }
            if(dfs(nei, node, graph, visited)){
                return true;
            }
        }
        return false;
    }
}
