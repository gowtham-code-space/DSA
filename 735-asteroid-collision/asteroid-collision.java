class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> stack = new Stack<>();
        for(int a : asteroids){
            if(a > 0) stack.push(a);
            else{
                while(!stack.isEmpty() && stack.peek() > 0 && stack.peek() < Math.abs(a)){
                    stack.pop();
                }
                if(!stack.isEmpty() && stack.peek() > 0 && stack.peek() == Math.abs(a)){
                    stack.pop();
                }
                else if(stack.isEmpty()) stack.push(a);
                else if(!stack.isEmpty() && stack.peek() < 0) stack.push(a);
            }
        }

        int n2 = stack.size();
        int[] res = new int[n2];
        for(int i=n2-1; i>=0 ;i--){
            res[i] = stack.pop();
        }
        return res;
    }
}