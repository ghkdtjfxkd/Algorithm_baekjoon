class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        boolean[] checked = new boolean[mat.length];
        List<Integer> indices = new ArrayList<>();

        for(int i = 0; i < mat[0].length; i++) {
            for(int j = 0; j < mat.length; j++) {
                if(checked[j]) continue;
                if(mat[j][i] == 0) {
                    checked[j] = true;
                    indices.add(j);
                }
            }
        }

        for(int i = 0; i < checked.length; i++) {
            if(!checked[i]) indices.add(i);
            if(indices.size() >= k) {
                int[] ans = new int[k];
                for(int n = 0; n < k; n++) ans[n] = indices.get(n); 
                return ans;
            }
        }

        return new int[k];
    }
}