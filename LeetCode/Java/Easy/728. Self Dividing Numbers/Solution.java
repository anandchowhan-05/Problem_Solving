class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=left;i<=right;i++){
            if(find(i)==true){
                list.add(i);
            }
        }
        return list;
    }
    public static boolean find(int n){
        int temp=n;
        while(temp>0){
            int d=temp%10;
            if(d==0) return false;
            if(n%d !=0){
                return false;
            }
            temp=temp/10;
        }
        return true;
    }
}