class Solution {
    public int scoreOfString(String s) {
        int score=0;
        for(int i=1;i<s.length();i++){
            int ch = s.charAt(i);
            int prev = s.charAt(i-1);

            score += Math.abs( (int)ch - (int)prev); 
        }
        return score;
    }
}