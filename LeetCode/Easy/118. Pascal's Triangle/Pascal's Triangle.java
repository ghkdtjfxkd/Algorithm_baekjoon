class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(List.of(1));

        for(int i = 1; i < numRows; i++) {
            List<Integer> prev = ans.get(i - 1);
            List<Integer> cur = new ArrayList<>();
            cur.add(1);
            for(int j = 1; j < i; j++) {
                cur.add(prev.get(j - 1) + prev.get(j));
            }
            cur.add(1);
            
            ans.add(cur);
        }

        return ans;
    }
}

/***
1
1 1
1 2 1
1 3 3 1
1 4 6 4 1
*/