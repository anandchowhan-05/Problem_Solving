class Solution {
    public long findPermutationDifference(String s, String t) {
        HashSet<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            set.add(s.charAt(i));
        }
        long ans=0;
       for(int i=0;i<26;i++){
        int p1=0;
        int p2=0;
        char c = (char)(97 + i);
        if(set.contains(c)){
            while(p1<s.length() && p2 < s.length()){
                if(s.charAt(p1)== c && t.charAt(p2)==c){
                    ans += (long)Math.abs(p1-p2);
                    p1++;
                    p2++;
                }else if(s.charAt(p1)== c && t.charAt(p2) != c){
                    p2++;
                }else if(s.charAt(p1) != c && t.charAt(p2)==c){
                    p1++;
                }else{
                    p1++;
                    p2++;
                }
            }
        }
       }
       return ans; 
    }
}