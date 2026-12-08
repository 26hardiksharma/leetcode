class Solution {
    public int[] finalPrices(int[] prices) {
        int[] arr = new int[prices.length];

        for(int i = 0;i<prices.length;i++) {
            int val = 0;
            for(int j = i+1;j<prices.length;j++) {
                if(prices[j]<=prices[i]) {
                    val = prices[j];
                    break;
                }
            }

            arr[i] = prices[i]-val;
        }
        return arr;
    }
}