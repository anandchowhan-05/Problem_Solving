class Solution {
    public String resultingString(String s) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int x = (ch-'a');
            if(!st.isEmpty()){
                if(Math.abs(x-st.peek())==1 || Math.abs(x-st.peek())==25){
                    st.pop();
                }else{
                    st.push(x);
                }
            }else{
                st.push(x);
            }
        }
        String rev="";
        for(int ele:st){
            rev += (char)('a' + ele);
        }
       return new StringBuilder(rev).toString();
    }
}