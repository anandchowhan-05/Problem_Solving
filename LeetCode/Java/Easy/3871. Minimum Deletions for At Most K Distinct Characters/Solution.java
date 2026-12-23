class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        HashSet<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
           char ch= s.charAt(i);
           freq[ch-'a']++;
           set.add(ch); 
        }
        
        int[] count=new int[set.size()];
        int x=0;
        for(int i=0;i<26;i++){
            if(freq[i]!=0) count[x++]=freq[i];
        }
        Arrays.sort(count);
        int sum=0;
        for(int i=0;i<count.length-k;i++){
            sum += count[i];
        }
    if(set.size() <= k) return 0;
    return sum;
    }
}