class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] time=new int[n];
        Stack<Integer> st=new Stack<>();
        int prev=0;
        for(String log:logs){
            String[] str=log.split(":");
            int x=Integer.parseInt(str[0]);
            int y=Integer.parseInt(str[2]);
            if(str[1].equals("start")){
                if(st.isEmpty()){
                    st.push(x);
                }else{
                    time[st.peek()] += y-prev;
                    st.push(x);
                }
                prev = y;
            }else if(str[1].equals("end")){
                time[st.peek()] +=y-prev+1;
                st.pop();
                prev = y+1;
            }
        }
        return time;
    }
}