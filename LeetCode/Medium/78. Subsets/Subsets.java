class Solution {
    List<List<Integer>> ans;
    public List<List<Integer>> subsets(int[] nums) {
        ans = new ArrayList<>();
        ans.add(new ArrayList<>());

        for(int i = 1; i <= nums.length; i++) {            
            for(int j = 0; j < nums.length; j++) {
                List<Integer> list = new ArrayList<>();
                list.add(nums[j]);
                subset(i - 1, j, list, nums);
            }
        }
        return ans;
    }

    void subset(int size, int idx, List<Integer> list, int[] nums) {
        if(size == 0) {
            ans.add(list);
            return;
        }

        for(int i = idx + 1; i < nums.length - size + 1; i++) {
            List<Integer> cur = new ArrayList<>(list);
            cur.add(nums[i]);
            subset(size - 1, i, cur, nums);
        }
    }
}