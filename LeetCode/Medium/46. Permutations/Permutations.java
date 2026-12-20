import java.util.*;

class Solution {

    List<List<Integer>> ans;
    public List<List<Integer>> permute(int[] nums) {
        ans = new ArrayList<>();
        for(int i = 0; i < nums.length; i++) {
            boolean[] visited = new boolean[nums.length];
            visited[i] = true;
            recursion(String.valueOf(nums[i]), nums, visited, nums.length - 1);
            visited[i] = false;
        }

        return ans;
    }

    void recursion(String cur, int[] nums, boolean[] visited, int left) {
        if(left == 0) {
            StringTokenizer st = new StringTokenizer(cur);
            List<Integer> li = new ArrayList<>();
            while(st.hasMoreTokens()) {
                li.add(Integer.parseInt(st.nextToken()));
            }
            ans.add(li);
            return;
        }

        for(int i = 0; i < nums.length; i++) {
            if(visited[i]) continue;
            visited[i] = true;
            
            recursion(cur + " " + nums[i], nums, visited, left - 1);
            visited[i] = false;
        }
    }
}