class Solution {
    public int firstUniqChar(String s) {
        int[] arr=new int[26];
        for(char a:s.toCharArray()){
            arr[a-97]++;
        }
        for(int i=0;i<s.length();i++){
            if((arr[s.charAt(i)-97])==1) return i;
        }
        return -1;
    }
}