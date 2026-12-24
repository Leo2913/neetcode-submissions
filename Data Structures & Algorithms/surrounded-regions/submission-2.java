class Solution {
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        int[][] directions = new int[][]{
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
        };
        for(int i = 0; i < rows; i++){
            if(board[i][0] == 'O'){
                q.offer(new int[]{i, 0});
                board[i][0] = '#';
            }
            if(board[i][cols - 1] == 'O'){
                q.offer(new int[]{i, cols - 1});
                board[i][cols - 1] = '#';
            }
        }
        for(int j = 0; j < cols; j++){
            if(board[0][j] == 'O'){
                q.offer(new int[]{0, j});
                board[0][j] = '#';
            }
            if(board[rows - 1][j] == 'O'){
                q.offer(new int[]{rows - 1, j});
                board[rows - 1][j] = '#';
            }
        }
        while(!q.isEmpty()){
            int[] cur = q.poll();
            for(int[] dir : directions){
                int x = cur[0] + dir[0];
                int y = cur[1] + dir[1];
                if(x >= 0 && y >= 0 && x < rows && y < cols && board[x][y] == 'O'){
                    q.offer(new int[]{x, y});
                    board[x][y] = '#';
                }
            }
        }
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(board[i][j] == 'O'){
                    board[i][j] = 'X';
                }else if(board[i][j] == '#'){
                    board[i][j] = 'O';
                }
            }
        }
    }
}
