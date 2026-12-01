class Solution {
    private List<String> res;
    public List<String> generateParenthesis(int n) {
        res = new ArrayList<>();
        backtrack(0, 0, n, new StringBuilder());
        return res;
    }

    private void backtrack(int openN, int closeN, int n, StringBuilder cur){
        if(openN == closeN && openN == n){
            res.add(cur.toString());
            return;
        }

        if(openN < n){
            cur.append('(');
            backtrack(openN + 1, closeN, n, cur);
            cur.deleteCharAt(cur.length() - 1);
        }
        if(openN > closeN){
            cur.append(')');
            backtrack(openN, closeN + 1, n , cur);
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}
