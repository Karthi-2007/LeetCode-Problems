class LRUCache {
    LinkedHashMap<Integer,Integer> map;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity = capacity;

        map = new LinkedHashMap<>(capacity,0.75f,true);
    }
    
    public int get(int key) {
        return map.getOrDefault(key , -1);

    }
    
    public void put(int key, int value) {
        map.put(key,value);

        if(map.size() > capacity){
            int firstkey = map.keySet().iterator().next();
            map.remove(firstkey);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */