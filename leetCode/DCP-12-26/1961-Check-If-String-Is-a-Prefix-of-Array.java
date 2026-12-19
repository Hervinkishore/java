class Solution {
    public boolean isPrefixString(String s, String[] words) {
        for(String word:words){
            if(s.length()==0) return true;
            else if(s.startsWith(word)){
                s=s.substring(word.length());
            }
            else{
                return false;
            }
        }
        return s.length()==0;
    }
}