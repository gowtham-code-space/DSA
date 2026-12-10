class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        int m = operations.length;
        for(int i=0; i<n; i++){
            map.put(nums[i], i);
        }

        for(int i=0; i<m; i++){
            int target = operations[i][0];
            int replace = operations[i][1];
            int idx = map.get(target);
            map.remove(target);
            map.put(replace, idx);
        }

        for(var entry : map.entrySet()){
            int k = entry.getKey();
            int v = entry.getValue();
            nums[v] = k;
        }
        return nums;
    }
}