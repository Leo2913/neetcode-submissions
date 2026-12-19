class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 0){
                    q.add(new int[]{i, j});
                }
            }
        }
        while(!q.isEmpty()){
            int[] node = q.poll();
            int x = node[0];
            int y = node[1];
            if(x - 1 >= 0 && grid[x - 1][y] == Integer.MAX_VALUE){
                q.add(new int[]{x - 1, y});
                grid[x - 1][y] = grid[x][y] + 1;
            }
            if(x + 1 < grid.length && grid[x + 1][y] == Integer.MAX_VALUE){
                q.add(new int[]{x + 1, y});
                grid[x + 1][y] = grid[x][y] + 1;
            }
            if(y - 1 >= 0 && grid[x][y - 1] == Integer.MAX_VALUE){
                q.add(new int[]{x, y - 1});
                grid[x][y - 1] = grid[x][y] + 1;
            }
            if(y + 1 < grid[0].length && grid[x][y + 1] == Integer.MAX_VALUE){
                q.add(new int[]{x, y + 1});
                grid[x][y + 1] = grid[x][y] + 1;
            }
        }
    }
}
