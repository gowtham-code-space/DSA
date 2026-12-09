class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length();
        for(int i=0; i<n; i++){
            char curr = s.charAt(i);
            if(curr == '(' || curr == '{' || curr == '['){
                st.push(curr);
            }
            else if(st.isEmpty()) return false;
            else if(curr == ')' && st.peek() != '(' || curr == ']' && st.peek() != '[' || curr == '}' && st.peek() != '{') return false;
            else st.pop();
        }
        return st.isEmpty();
    }
}