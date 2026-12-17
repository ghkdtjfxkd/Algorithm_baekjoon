import java.util.*;

class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> a - b);

        for(int i : nums) {
            pq.offer(i);
            if(pq.size() > k) pq.poll();
        }
        
        return pq.poll();
    }
}