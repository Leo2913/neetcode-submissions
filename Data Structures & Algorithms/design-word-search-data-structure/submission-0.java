class WordDictionary {
    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur = root;
        for(char c : word.toCharArray()){
            if(!cur.kids.containsKey(c)){
                cur.kids.put(c, new TrieNode());
            }
            cur = cur.kids.get(c);
        }
        cur.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    private boolean dfs(TrieNode root, String word, int index){
        TrieNode cur = root;
        for(int i = index; i < word.length(); i++){
            char c = word.charAt(i);
            if(c == '.'){
                for(TrieNode kid : cur.kids.values()){
                    if(dfs(kid, word, i + 1)){
                        return true;
                    }
                }
                return false;
            }else{
                if(!cur.kids.containsKey(c)){
                    return false;
                }
                cur = cur.kids.get(c);
            }
        }
        return cur.isEnd;
    }
}

class TrieNode{
    HashMap<Character, TrieNode> kids;
    boolean isEnd;

    public TrieNode(){
        kids = new HashMap<>();
        isEnd = false;
    }
}
