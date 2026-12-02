class Solution {
    public int[] sortedSquares(int[] nums) {
        int i = 0;
        int j = nums.length-1;
        int idx = nums.length -1;
        int[] arr = new int[nums.length];
        while(i<=j) {
            int x = nums[i]*nums[i];
            int y = nums[j]*nums[j];

            if(x>y) {
                arr[idx--] = x;
                i++;
            } else {
                arr[idx--] = y;
                j--;
            }
        }
        return arr;
    }
}