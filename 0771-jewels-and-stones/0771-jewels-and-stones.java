class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashSet<Character> s = new HashSet<>();
        int count = 0;
        for(char ch: jewels.toCharArray()) s.add(ch);

        for(char i : stones.toCharArray()) {
            if(s.contains(i)) count++;
        }

        return count;
    }
}