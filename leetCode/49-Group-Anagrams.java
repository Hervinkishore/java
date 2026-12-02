class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        for(String s:strs){
            char[] chars=s.toCharArray();
            Arrays.sort(chars);
            String key=new String(chars);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }
    public boolean anagram(String x,String y){
        if(x.length()!=y.length()) return false;
        else{
            int[] arr=new int[26];
            for(int i=0;i<x.length();i++){
                arr[x.charAt(i)-'a']++;
                arr[y.charAt(i)-'a']--;
            }
            for(int i=0;i<arr.length;i++){
                if(arr[i]!=0) return false;
            }
            return true;
        }
    }
}