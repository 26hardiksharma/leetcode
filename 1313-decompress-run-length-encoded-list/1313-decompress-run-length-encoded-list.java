class Solution {
    public int[] decompressRLElist(int[] nums) {
        int size = 0;
        for(int var = 0;var<nums.length;var+=2) {
            size += nums[var];
        }
        int[] ans = new int[size];
        int idx = 0;
        int i = 0;
        int j = 1;

        while(j<nums.length) {
            int freq = nums[i];
            int num = nums[j];

            i+=2;
            j+=2;

            for(int k = 0;k<freq;k++) {
                ans[idx++] = num;
            }
        }

        return ans;
    }
}