class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
       HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<word.length();i++){
            char ch = word.charAt(i); 
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int ans=0;
        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            if(!map.containsKey(ch)) continue;
            int x = map.get(ch);
            if(x >= limits[i]){
                ans +=limits[i];
            }else{
                ans += x;
            }
        }
        return ans;
    }
}