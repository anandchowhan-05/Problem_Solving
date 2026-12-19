class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str="";
        for (String prefix:words){
            str = str + prefix;
            if(str.equals(s)){
                return true;
            }
        }
        return false;
    }
}