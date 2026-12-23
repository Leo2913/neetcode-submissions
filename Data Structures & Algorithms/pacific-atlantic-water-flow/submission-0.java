class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];
        int[][] directions = new int[][]{
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };
        Queue<int[]> pacificQueue = new ArrayDeque<>();
        Queue<int[]> atlanticQueue = new ArrayDeque<>();
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < rows; i++){
            pacificQueue.offer(new int[]{i, 0});
            pacific[i][0] = true;
            atlanticQueue.offer(new int[]{i, cols - 1});
            atlantic[i][cols - 1] = true;
        }
        for(int i = 0; i < cols; i++){
            pacificQueue.offer(new int[]{0, i});
            pacific[0][i] = true;
            atlanticQueue.offer(new int[]{rows - 1, i});
            atlantic[rows - 1][i] = true;
        }
        while(!pacificQueue.isEmpty()){
            int[] cur = pacificQueue.poll();
            for(int[] dir : directions){
                int x = cur[0] + dir[0];
                int y = cur[1] + dir[1];
                if(x >= 0 && x < rows && y >=0 && y < cols && pacific[x][y] == false && heights[x][y] >= heights[cur[0]][cur[1]]){
                    pacificQueue.offer(new int[]{x, y});
                    pacific[x][y] = true;
                }
            }
        }
        while(!atlanticQueue.isEmpty()){
            int[] cur = atlanticQueue.poll();
            for(int[] dir : directions){
                int x = cur[0] + dir[0];
                int y = cur[1] + dir[1];
                if(x >= 0 && x < rows && y >=0 && y < cols && atlantic[x][y] == false && heights[x][y] >= heights[cur[0]][cur[1]]){
                    atlanticQueue.offer(new int[]{x, y});
                    atlantic[x][y] = true;
                }
            }
        }
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(pacific[i][j] && atlantic[i][j]){
                    res.add(new ArrayList<>(Arrays.asList(i, j)));
                }
            }
        }        
        return res;
        
    }
}
