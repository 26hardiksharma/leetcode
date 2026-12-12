class Solution {
    public long maxProduct(int[] nums) {
        Integer[] arr = new Integer[nums.length];
        for(int i = 0;i<nums.length;i++) {
            arr[i] = nums[i];
        }
        Arrays.sort(arr, (a, b) -> {
            // int diff = Math.abs(a) - Math.abs(b);
            // return diff != 0 ? diff : a - b;

            return Math.abs(a) - Math.abs(b);
        });
  
        int v1 = arr[nums.length-1];
        int v2 = arr[nums.length-2];
        long k = (long)v1*v2;
        if(k >0) {
            return (long)k*100000;
        } else if(k<0) {
            return (long)k*(-100000);
        } else return (long)0;
        

        
        
    }
}