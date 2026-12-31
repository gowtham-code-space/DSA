class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums2.length;
        Stack<Integer> st = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=n-1; i>=0; i--){
            int curr = nums2[i];
            while(!st.isEmpty() && st.peek() <= curr){
                st.pop();
            }
            if(!st.isEmpty()) map.put(curr, st.peek());
            st.push(curr);
        }

        for(int i=0; i<nums1.length; i++){
            int curr = nums1[i];
            if(map.containsKey(curr)){
                nums1[i] = map.get(curr);
            }
            else nums1[i] = -1;
        }
        return nums1;

    }
}