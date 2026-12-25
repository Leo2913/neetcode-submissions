class Solution {
    private HashMap<Integer, List<Integer>> graph = new HashMap<>();
    private Set<Integer> visited = new HashSet<>();
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        for(int i = 0; i < numCourses; i++){
            graph.put(i, new ArrayList<>());
        }
        for(int[] cur : prerequisites){
            graph.get(cur[0]).add(cur[1]);
        }
        for(int i = 0; i < numCourses; i++){
            if(hasCycle(i)){
                return false;
            }
        }
        return true;
    }

    private boolean hasCycle(int crs){
        if(visited.contains(crs)){
            return true;
        }
        if(graph.get(crs).isEmpty()){
            return false;
        }
        visited.add(crs);
        for(int nei : graph.get(crs)){
            if(hasCycle(nei)){
                return true;
            }
        }
        visited.remove(crs);
        graph.put(crs, new ArrayList<>());
        return false;
    }
}
