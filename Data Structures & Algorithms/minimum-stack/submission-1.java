class MinStack {
    Stack<Integer> s;
    Stack<Integer> ms;

    public MinStack() {
        s = new Stack<>();
        ms = new Stack<>();
    }
    
    public void push(int val) {
        s.push(val);
        if(ms.isEmpty()){
            ms.push(val);
        }else{
            ms.push(Math.min(val,ms.peek()));
        }
    }
    
    public void pop() {
        if(!s.isEmpty()){
            s.pop();
            ms.pop();
        }
    }
    
    public int top() {
        if(s.isEmpty()){
            return -1;
        }
        return s.peek();
    }
    
    public int getMin() {
        if(ms.isEmpty()){
            return -1;
        }
        return ms.peek();
    }
}
