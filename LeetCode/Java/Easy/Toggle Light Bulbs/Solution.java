class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        for(int ele:bulbs){
            if(list.contains(ele)){
                list.remove((Integer)ele);
            }else{
                list.add(ele);
            }
        }
        Collections.sort(list);
        return list;
    }
}