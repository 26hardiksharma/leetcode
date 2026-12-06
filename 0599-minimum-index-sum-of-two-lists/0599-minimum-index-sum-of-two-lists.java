class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String,Integer> m1 = new HashMap<>();
        List<String> l = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        int idx = 0;
        for(String i: list1) {
            m1.put(i,idx++);
        }
        int size = list2.length;
        for(int i = 0;i<size;i++) {
            String s = list2[i];

            if(!m1.containsKey(s)) continue;

            int k = m1.get(s);
            if(i + k >min) continue;
            if(i + k<min) {
                min = i+k;
                l.clear();
            } 
            l.add(s);

        }

        String[] arr = new String[l.size()];

        idx = 0;

        for(String i: l) {
            arr[idx++] = i;
        }

        return arr;
    }
}