import java.util.*;

class RandomizedSet {

    Map<Integer, Integer> idxMap;
    List<Integer> keys;
    Random random = new Random();
    public RandomizedSet() {
        idxMap = new HashMap<>();
        keys = new ArrayList<>();
    }
    
    public boolean insert(int val) {
        if(idxMap.containsKey(val)) {
            return false;
        }
        idxMap.put(val, keys.size());
        keys.add(val);
        return true;
    }
    
    public boolean remove(int val) {
        if(!idxMap.containsKey(val)) {
            return false;
        }
        int idx = idxMap.get(val);
        int last = keys.get(keys.size() - 1);

        keys.set(idx, last);     
        idxMap.put(last, idx);   
        keys.remove(keys.size() - 1);
        idxMap.remove(val);
        return true;
    }
    
    public int getRandom() {
        int idx = random.nextInt(keys.size());
        return keys.get(idx);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */