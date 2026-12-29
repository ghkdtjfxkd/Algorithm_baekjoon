import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals , (a, b) -> {
            if(a[0] == b[0]) return a[1] - b[1];
            return a[0] - b[0];
        });

        List<int[]> list = new ArrayList<>();

        int start = intervals[0][0];
        int end = intervals[0][1];

        for(int i = 0; i < intervals.length; i++) {
            int[] cur = intervals[i];

            if(cur[0] <= end) {
                end = Math.max(end, cur[1]);
                start = Math.min(start, cur[0]);
            } else {
                list.add(new int[]{start, end});

                start = cur[0];
                end = cur[1];
            }
        }

        list.add(new int[]{start, end});

        int[][] ans = new int[list.size()][2];

        for(int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }
        return ans;
    }
}