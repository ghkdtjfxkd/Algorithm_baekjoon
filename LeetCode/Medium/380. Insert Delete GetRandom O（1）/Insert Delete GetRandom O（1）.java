import java.util.*;

class RandomizedSet {

    Map<Integer, Integer> idxMap;
    List<Integer> vals;
    Random ran;

    public RandomizedSet() {
        idxMap = new HashMap<>();
        vals = new ArrayList<>();
        ran = new Random();
    }
    
    public boolean insert(int val) {
        if(idxMap.containsKey(val)) {
            return false;
        } else {
            vals.add(val);
            idxMap.put(val, vals.size() - 1);
            return true;
        }
    }
    
    public boolean remove(int val) {
        if(!idxMap.containsKey(val)) {
            return false;
        } else {
            int idx = idxMap.get(val);
            int last = vals.getLast();

            vals.set(idx, last);
            idxMap.replace(last, idx);
            idxMap.remove(val);
            vals.remove(vals.size() - 1);
            
            return true;
        }
    }
    
    public int getRandom() {
        int ranIdx = ran.nextInt(0, vals.size());

        return vals.get(ranIdx);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */