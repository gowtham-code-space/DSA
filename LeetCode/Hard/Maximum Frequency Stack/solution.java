class FreqStack {
    HashMap<Integer, Integer> freq;
    HashMap<Integer, Stack<Integer>> group;
    int maxFreq = 0;

    public FreqStack() {
        freq = new HashMap<>();
        group = new HashMap<>();
    }
    
    public void push(int val) {
        int currFreq = freq.getOrDefault(val, 0) + 1;
        freq.put(val, currFreq);
        group.computeIfAbsent(currFreq, k -> new Stack<Integer>()).push(val);
        maxFreq = Math.max(currFreq, maxFreq);
    }
    
    public int pop() {
        Stack<Integer> currStack = group.get(maxFreq);
        int val = currStack.pop();
        freq.put(val, freq.get(val) - 1);
        if(currStack.isEmpty()) maxFreq--;

        return val;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */