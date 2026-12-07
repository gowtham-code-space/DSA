class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        fn(candidates, target, 0, 0, curr, res);
        return res;
    }
    public void fn(int[] arr, int target, int i, int sum, List<Integer> curr ,List<List<Integer>> res){
        if(target == sum){
            res.add(new ArrayList<>(curr));
            return;
        }
        if(i >= arr.length || sum > target){
            return;
        }

        curr.add(arr[i]);
        fn(arr, target, i, sum + arr[i], curr, res);
        
        curr.remove(curr.size()-1);
        fn(arr, target, i+1 , sum, curr, res);
    }
}