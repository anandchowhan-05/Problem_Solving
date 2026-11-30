class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=left;i<=right;i++){
            if(i%10==0) continue;
            int n=i;
            int x=i;
            boolean isValue=true;
            while(x!=0){
                int d=x%10;
                if(d%10==0){
                    isValue=false;
                    break;
                } 
                if(n%d !=0) isValue=false;
                x=x/10; 
            }
            if(isValue) list.add(i);
        }
        return list;
    }
}