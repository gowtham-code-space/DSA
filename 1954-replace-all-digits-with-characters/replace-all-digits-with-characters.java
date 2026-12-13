class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i=0; i<n; i++){
            char chr = s.charAt(i);
            if(i % 2 == 1){
                sb.append(convert(i-1, i, s));
            }
            else{
                sb.append(chr);
            }
        }
        return sb.toString();
    }

    public char convert(int idx1, int idx2, String s){
        char chr = s.charAt(idx1);
        int num = s.charAt(idx2) - '0';
        return (char)(chr + num);
    }
}