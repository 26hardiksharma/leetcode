class Solution {
    public String destCity(List<List<String>> paths) {
        HashMap<String,String> map = new HashMap<>();

        for(List<String> l: paths) {
            map.put(l.get(0),l.get(1));
        }

        String curr = paths.get(0).get(0);

        while(true) {
            if(!map.containsKey(curr)) return curr;
            curr = map.get(curr);
        }

    }
}