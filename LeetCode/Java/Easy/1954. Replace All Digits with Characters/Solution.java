class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(i%2==0){
                 sb.append(ch);
            }else{
                char prev = s.charAt(i-1);
                int digit = ch - '0';
                char next = (char)(prev + digit);
                sb.append(next); 
            }
        }
        return sb.toString();
    }
}