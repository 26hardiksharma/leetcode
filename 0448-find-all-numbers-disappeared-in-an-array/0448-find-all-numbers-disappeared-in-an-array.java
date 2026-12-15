class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> s = new HashSet<>();

        List<Integer> l = new ArrayList<>();

        for(int i: nums) s.add(i);

        int n = nums.length;

        for(int i = 1;i<=n;i++) {
            if(!s.contains(i)) l.add(i);
        }

        return l;
    }
}