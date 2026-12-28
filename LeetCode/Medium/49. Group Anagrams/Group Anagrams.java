import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs) {
            char[] cs = s.toCharArray();
            Arrays.sort(cs);
            String sorted = new String(cs);

            map.computeIfAbsent(sorted, k -> new ArrayList<>()).add(s);        
        }

        return map.values().stream().toList();
    }
}