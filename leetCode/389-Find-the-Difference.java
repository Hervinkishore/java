class Solution {
    public char findTheDifference(String s, String t) {
        int[] arr=new int[26];
        for(char letter:t.toCharArray()){
            arr[letter-'a']++;
        }
        for(char letter:s.toCharArray()){
            arr[letter-'a']--;
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1) return (char)(i+'a');
        }
        return 'a';
    }
}