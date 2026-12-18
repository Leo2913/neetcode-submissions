class Solution {
    public int numIslands(char[][] grid) {
        int res = 0;
        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[0].length; c++){
                if(grid[r][c] == '1'){
                    res++;
                    track(grid, r, c);
                }
            }
        }
        return res;
    }

    private void track(char[][] grid, int x, int y){
        if(x < 0 || x >= grid.length || y < 0 || y >= grid[0].length || grid[x][y] == '0'){
            return;
        }else{
            grid[x][y] = '0';
            track(grid, x - 1, y);
            track(grid, x + 1, y);
            track(grid, x, y - 1);
            track(grid, x, y + 1);
        }
    }
}
