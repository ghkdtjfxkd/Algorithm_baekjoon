class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> cnt = new HashMap<>();
        for(char c : tasks) cnt.merge(c, 1, Integer::sum);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[1] - a[1]
        );

        for(char c : cnt.keySet()) pq.offer(new int[] {c, cnt.get(c)});

        int time = 0;
        Deque<int[]> waiting = new ArrayDeque<>();

        while(!pq.isEmpty() || !waiting.isEmpty()) {
            time++;

            if(!pq.isEmpty()) {
                int[] work = pq.poll();
                work[1]--;

                if(work[1] > 0) {
                    waiting.add(new int[] {work[0], work[1], time + n});
                }
            }

            if(!waiting.isEmpty() && waiting.peek()[2] == time) {
                int[] wait = waiting.poll();
                pq.offer(new int[] {wait[0], wait[1]});
            }
        }

        return time;
    }
}