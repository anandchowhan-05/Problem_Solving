class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> list=new ArrayList<>();
        int j=0;
        int i=1;
        while(j<target.length && i<=n){
            if(target[j]==i){
                list.add("Push");
                j++;
                i++;
            }else{
                list.add("Push");
                list.add("Pop");
                i++;
            }
        }
        return list;
    }
}