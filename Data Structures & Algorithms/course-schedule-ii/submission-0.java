class Solution {
    private HashMap<Integer, List<Integer>> graph;
    private HashSet<Integer> visited;
    private HashSet<Integer> completed;
    private List<Integer> res;
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        graph = new HashMap<>();
        visited = new HashSet<>();
        completed = new HashSet<>();
        res = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            graph.put(i, new ArrayList<>());
        }
        for(int[] pre : prerequisites){
            graph.get(pre[0]).add(pre[1]);
        }
        for(int i = 0; i < numCourses; i++){
            if(hasCycle(i)){
                return new int[0];
            }
        }
        int[] ans = new int[numCourses];
        int count = 0;
        for(int val : res){
            ans[count++] = val;
        }
        return ans;

    }

    private boolean hasCycle(int crs){
        if(visited.contains(crs)){
            return true;
        }
        if(completed.contains(crs)){
            return false;
        }
        visited.add(crs);
        
        for(int nei : graph.get(crs)){
            if(hasCycle(nei)){
                return true;
            }
        }
        visited.remove(crs);
        completed.add(crs);
        res.add(crs);
        return false;
    }

}
