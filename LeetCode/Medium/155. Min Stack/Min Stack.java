import java.util.*;

class MinStack {
    private Deque<Integer> dq;
    private Deque<Integer> mins;

    public MinStack() {
        dq = new ArrayDeque<>();    
        mins = new ArrayDeque<>();    
    }
    
    public void push(int value) {
        if(dq.isEmpty()) {
            mins.push(value);
        } else {
            mins.push(Math.min(mins.peek(), value));
        }
        dq.push(value);
    }
    
    public void pop() {
        dq.pop();
        mins.pop();
    }
    
    public int top() {
        return dq.peek();
    }
    
    public int getMin() {
        return mins.peek();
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