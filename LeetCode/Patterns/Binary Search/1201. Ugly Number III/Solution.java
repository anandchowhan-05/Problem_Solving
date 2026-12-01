class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=2;i<=100000;i++){
            if(i%a==0 || i%b==0 || i%c==0){
               set.add(i);
            }
        }
        int res=0;
        int cnt=0;
        for(int ele:set){
            cnt++;
            if(n==cnt){
                res=ele;
            }
        }
        return res;
    }
}