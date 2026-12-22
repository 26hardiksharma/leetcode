class Solution {
    public boolean detectCapitalUse(String word) {

        if(word.equals(word.toLowerCase())) return true;

        if(word.equals(word.toUpperCase())) return true;

        if(word.charAt(0) < 65 || word.charAt(0)>90) return false;
        int count = 0;
        for(int i = 0;i<word.length();i++) {
            if(word.charAt(i) >= 65 && word.charAt(i)<=90) count ++;

            if(count >1) return false;
        }
        
        return true;
    }
}