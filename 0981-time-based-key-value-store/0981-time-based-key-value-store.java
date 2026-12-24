class Entry {
    String value;
    int timestamp;

    public Entry(String value,int timestamp) {
        this.value = value;
        this.timestamp = timestamp;
    }
}

class TimeMap {
    HashMap<String,ArrayList<Entry>> map = new HashMap<>();
    public TimeMap() {

    }
    
    public void set(String key, String value, int timestamp) {
        Entry n = new Entry(value,timestamp);
        if(!map.containsKey(key)) {
            map.put(key,new ArrayList<>());
        }

        map.get(key).add(n);
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)) return "";
        ArrayList<Entry> l = map.get(key);
        return search(l,timestamp);
    }

    public String search(ArrayList<Entry> l,int timestamp) {
        int low = 0;
        int high = l.size()-1;

        while(low<=high) {
            int mid = low + (high-low)/2;
            Entry e = l.get(mid);
            if(e.timestamp == timestamp) return e.value;

            if(e.timestamp>timestamp) {
                high = mid -1;
            } else {
                low = mid+1;
            }
        }
        if(low == 0) return "";
        return l.get(low-1).value;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */