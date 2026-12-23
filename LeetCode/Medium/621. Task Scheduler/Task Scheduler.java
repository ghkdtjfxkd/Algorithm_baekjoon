import java.util.*;

class Solution {
    public int leastInterval(char[] tasks, int n) {
        if(n == 0) return tasks.length;

        Map<Character, Integer> left = new HashMap<>();
        for(char c : tasks) left.merge(c, 1, Integer::sum);

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i: left.values()) pq.offer(i);

        Deque<int[]> q = new ArrayDeque<>();

        int time = 0;
        while(!pq.isEmpty() || !q.isEmpty()) {
            time++;

            if(!q.isEmpty() && q.peek()[1] == time) {
                pq.offer(q.poll()[0]);
            }

            if(!pq.isEmpty()) {
                int cur = pq.poll();
                cur--;
                if(cur > 0) {
                    q.add(new int[]{cur, time + n + 1});
                }
            }
        }

        return time;        
    }
}