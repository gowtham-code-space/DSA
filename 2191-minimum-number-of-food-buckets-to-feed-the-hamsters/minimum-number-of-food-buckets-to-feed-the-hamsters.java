class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int cnt = 0;
        int i = 0;
        while(i < n){
            char curr = hamsters.charAt(i);
            if(curr == 'H'){
                if(i<n-1 && hamsters.charAt(i+1) == '.'){
                    cnt++;
                    i+=3;
                }
                else if(i>0 && hamsters.charAt(i-1) == '.'){
                    cnt++;
                    i++;
                }
                else return -1;
            }
            else i++;
        }

        return cnt;
    }
}