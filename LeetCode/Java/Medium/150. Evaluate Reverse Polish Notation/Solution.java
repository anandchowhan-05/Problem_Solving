class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for (String s : tokens) {

            if (s.equals("+") || s.equals("-") ||
                s.equals("*") || s.equals("/")) {

                int y = st.pop();
                int x = st.pop();

                if (s.equals("+")) {
                    st.push(x + y);
                } 
                else if (s.equals("-")) {
                    st.push(x - y);
                } 
                else if (s.equals("*")) {
                    st.push(x * y);
                } 
                else if (s.equals("/")) {
                    st.push(x / y);
                }

            } else {
                st.push(Integer.parseInt(s));
            }
        }

        return st.pop();
    }
}