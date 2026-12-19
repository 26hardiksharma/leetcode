class Solution {
    public void rotate(int[] nums, int k) {
        k= k % nums.length;
        int[] buffer = new int[k];
        int idx = 0;
        for(int i = nums.length-k;i<nums.length;i++) {
            buffer[idx++] = nums[i];
            System.out.print(nums[i]+" ");
        }
        for(int x=nums.length-k-1;x>=0;x--) {
            nums[x+k] = nums[x];
        }

        for(int i = 0;i<k;i++) {
            nums[i] = buffer[i];
        }

    }
}