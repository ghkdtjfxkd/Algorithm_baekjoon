import java.util.*;

class MinStack {
    Deque<Integer> st;
    Map<Integer, Integer> minMap;
    public MinStack() {
        st = new ArrayDeque<>();
        minMap = new HashMap<>();
    }
    
    public void push(int value) {
        st.push(value);
        int cur = st.size();
        
        if(cur == 1) {
            minMap.put(cur, value);
        } else {
            minMap.put(cur, Math.min(minMap.get(cur -1), value));
        }
         
    }
    
    public void pop() {
        minMap.remove(st.size());
        st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minMap.get(st.size());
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