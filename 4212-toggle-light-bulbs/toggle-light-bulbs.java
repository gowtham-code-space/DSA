class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Boolean> map = new HashMap<>();
        ArrayList<Integer> res = new ArrayList<>();

        int n = bulbs.size();
        for(int i=0; i<n; i++){
            int num = bulbs.get(i);
            if(!map.containsKey(num)){
                map.put(num, true);
            }
            else{
                map.put(num, !map.get(num));
            }
        }

        for(var curr : map.entrySet()){
            int k = curr.getKey();
            boolean state = curr.getValue();
            if(state) res.add(k);
        }
        Collections.sort(res);
        return res;
    }
}