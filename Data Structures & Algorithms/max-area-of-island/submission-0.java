class Solution {
    private int area;
    public int maxAreaOfIsland(int[][] grid) {
        int max = 0;
        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[0].length; c++){
                if(grid[r][c] == 1){
                    area = 0;
                    track(grid, r, c);
                    max = Math.max(max, area);
                }
            }
        }
        return max;
    }

    private void track(int[][] grid, int x, int y){
        if(x < 0 || y < 0 || x >= grid.length || y >= grid[0].length || grid[x][y] == 0){
            return;
        }
        area++;
        grid[x][y] = 0;
        track(grid, x + 1, y);
        track(grid, x - 1, y);
        track(grid, x, y + 1);
        track(grid, x, y - 1);
    }
}
