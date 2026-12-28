import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i : nums) map.merge(i, 1, Integer::sum);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[1] - b[1]
        );

        for(int i : map.keySet()) {
            pq.offer(new int[] {i, map.get(i)});
            if(pq.size() > k) {
                int cur[] = pq.poll();
            }
        }

        int[] ans = new int[k];

        for(int i = 0; i < k; i++) ans[i] = pq.poll()[0];

        return ans;
    }
}