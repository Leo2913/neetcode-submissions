class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>(n);
        int[] queen = new int[n];
        Set<Integer> cols = new HashSet<>();
        Set<Integer> dig1 = new HashSet<>();
        Set<Integer> dig2 = new HashSet<>();
        backtrack(0, n, queen, cols, dig1, dig2, res);
        return res;
    }

    private void backtrack(int rows, int n, int[] queen, Set<Integer> cols, Set<Integer> dig1, Set<Integer> dig2, List<List<String>> res){
        if(rows == n){
            List<String> board = new ArrayList<>();
            for(int i = 0; i < n; i++){
                char[] r = new char[n];
                Arrays.fill(r, '.');
                r[queen[i]] = 'Q';
                board.add(new String(r));
            }
            res.add(board);
            return;
        }
        for(int col = 0; col < n; col++){
            if(cols.contains(col) || dig1.contains(rows - col) || dig2.contains(rows + col)){
                continue;
            }
            queen[rows] = col;
            cols.add(col);
            dig1.add(rows - col);
            dig2.add(rows + col);
            backtrack(rows + 1, n, queen, cols, dig1, dig2, res);
            cols.remove(col);
            dig1.remove(rows - col);
            dig2.remove(rows + col);
        }
    }
}
