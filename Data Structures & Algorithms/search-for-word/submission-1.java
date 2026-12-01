class Solution {
    boolean res;
    public boolean exist(char[][] board, String word) {
        res = false;
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                find(board, i, j, 0, word);
                if(res){
                    break;
                }
            }
        }
        return res;
    }

    private void find(char[][] board, int x, int y, int i, String word){
        if(board[x][y] != word.charAt(i)){
            return;
        }
        if(i == word.length() - 1){
            res = true;
            return;
        }
        
        char temp = board[x][y];
        board[x][y] = '#';
        
        if(x < board.length - 1){
            find(board, x + 1, y, i + 1, word);
        }
        if(x > 0){
            find(board, x - 1, y, i + 1, word);
        }
        
        if(y < board[0].length - 1){
            find(board, x, y + 1, i + 1, word);
        }
        if(y > 0){
            find(board, x, y - 1, i + 1, word);
        }
        
        board[x][y] = temp;
    }
}
