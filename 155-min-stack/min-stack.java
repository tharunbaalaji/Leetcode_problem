class MinStack {
Stack<Integer>stack;
Stack<Integer>minstack;
    public MinStack() {
        stack=new Stack<>();
        minstack=new Stack<>();
        
    }
    
    public void push(int value) {
        stack.push(value);
        if(minstack.isEmpty() || value<=minstack.peek())
        {
            minstack.push(value);
        }
        
    }
    
    public void pop() {
        int removed=stack.pop();
        
        if(!minstack.isEmpty() && minstack.peek()==removed)
        {
            minstack.pop();
        }
        
    }
    
    public int top() {
        if(stack.isEmpty())
        {
            return -1;
        }   
        return stack.peek();
        
    }
    
    public int getMin() {
        if(minstack.isEmpty())
        {
            return -1;
        }
        return minstack.peek();
        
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