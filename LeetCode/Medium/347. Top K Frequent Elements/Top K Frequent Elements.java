import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for(int i : nums) count.merge(i, 1, Integer::sum);
        
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[1] - a[1]
        );

        for(int i : count.keySet()) {
            pq.offer(new int[] {i , count.get(i)});
        }

        int[] ans = new int[k];

        for(int i = 0; i < k; i++) {
            ans[i] = pq.poll()[0];
        }
        return ans;
    }
}