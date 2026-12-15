class Solution {
    public int longestValidParentheses(String s) {
        int n = s.length();
        int close = 0, open = 0, res = 0;
        for(int i=0; i<n; i++){
            char curr = s.charAt(i);
            if(curr == '(') open++;
            else close++;

            if(close > open){
                open = 0;
                close = 0;
            }
            else if(close == open) res = Math.max(open * 2, res);
        }
        close = 0;
        open = 0;
        for(int i=n-1; i>=0; i--){
            char curr = s.charAt(i);
            if(curr == '(') open++;
            else close++;

            if(open > close){
                open = 0;
                close = 0;
            }
            else if(close == open) res = Math.max(open * 2, res);
        }
        return res;
    }
}