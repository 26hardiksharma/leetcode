class Solution {
    public int heightChecker(int[] heights) {
        int[] expected = new int[heights.length];
        int idx = 0;
        for(int i:heights) {
            expected[idx++] = i;
        }

        Arrays.sort(heights);

        int count = 0;

        for(int i = 0;i<heights.length;i++) {
            if(expected[i]!=heights[i]) count++;
        }

        return count;
    }
}