class Solution {
    private Set<String> res;
    private boolean[][] visited;
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for(String word : words){
            root.addWord(word);
        }
        int ROWS = board.length;
        int COLS = board[0].length;
        visited = new boolean[ROWS][COLS];
        res = new HashSet<>();
        for(int r = 0; r < ROWS; r++){
            for(int c = 0; c < COLS; c++){
                dfs(board, r, c, root, "");
            }
        }
        return new ArrayList<>(res);
    }

    private void dfs(char[][] board, int r, int c, TrieNode node, String word){
        int ROWS = board.length;
        int COLS = board[0].length;
        if(r < 0 || c < 0 || r >= ROWS || c >= COLS || visited[r][c] || !node.children.containsKey(board[r][c])){
            return;
        }
        visited[r][c] = true;
        node = node.children.get(board[r][c]);
        word += board[r][c];
        if(node.isEnd){
            res.add(word);
        }
        dfs(board, r + 1, c, node, word);
        dfs(board, r - 1, c, node, word);
        dfs(board, r, c + 1, node, word);
        dfs(board, r, c - 1, node, word);

        visited[r][c] = false;
    }
}

class TrieNode {
    Map<Character, TrieNode> children;
    boolean isEnd;

    public TrieNode(){
        children = new HashMap<>();
        isEnd = false;
    }

    public void addWord(String word){
        TrieNode cur = this;
        for(char c : word.toCharArray()){
            cur.children.putIfAbsent(c, new TrieNode());
            cur = cur.children.get(c);
        }
        cur.isEnd = true;
    }
}
