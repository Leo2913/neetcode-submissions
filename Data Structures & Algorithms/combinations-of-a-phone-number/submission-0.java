class Solution {
    private Map<Integer, String> map = new HashMap<>(Map.of(
        2, "abc",
        3, "def",
        4, "ghi",
        5, "jkl",
        6, "mno",
        7, "pqrs",
        8, "tuv",
        9, "wxyz"
    ));
    private List<String> res;
    public List<String> letterCombinations(String digits) {
        res = new ArrayList<>();
        if(digits.isEmpty()){
            return res;
        }
        backtrack(digits, 0, new StringBuilder());
        return res;
    }
    private void backtrack(String digits, int index, StringBuilder cur){
        if(cur.length() == digits.length()){
            res.add(cur.toString());
            return;
        }
        char[] c = map.get(digits.charAt(index) - '0').toCharArray();
        for(char ch : c){
            cur.append(ch);
            backtrack(digits, index + 1, cur);
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}
