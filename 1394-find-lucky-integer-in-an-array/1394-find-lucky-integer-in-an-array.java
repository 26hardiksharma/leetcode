class Solution {
    public int findLucky(int[] arr) {
        int[] freq= new int[501];

        for(int i: arr) freq[i]++;

        int max = Integer.MIN_VALUE;

        for(int i : freq) {
            if(i == freq[i]) {
                max = Math.max(i,max);
            }
        }

        if(max == 0) return -1;

        return max;
    }
}