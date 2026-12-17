class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int[] res=new int[spells.length];
        int b=0;
        for(int i=0;i<spells.length;i++){
            int cnt=0;
            for(int j=0;j<potions.length;j++){
                long ans = (long)(spells[i]*potions[j]);
                if(ans >= success) cnt++;
            }
            res[b++]=cnt;
        }
        return res;
    }
}