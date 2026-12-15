class MinStack {
    Stack<Integer> stack = new Stack<>();;
    Stack<Integer> minStack = new Stack<>();;
    public MinStack() {
    }
    
    public void push(int value) {
        stack.push(value);
        if(minStack.isEmpty()){
            minStack.push(value);
        }
        else{
            int temp = Math.min(value, minStack.peek());
            minStack.push(temp);
        }
        
    }
    
    public void pop() {
        if(!stack.isEmpty()){
            stack.pop();
            minStack.pop();
        }
    }
    
    public int top() {
        if(!stack.isEmpty()) return stack.peek();
        return -3;
    }
    
    public int getMin() {
        if(!minStack.isEmpty()) return minStack.peek();
        return -1;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */