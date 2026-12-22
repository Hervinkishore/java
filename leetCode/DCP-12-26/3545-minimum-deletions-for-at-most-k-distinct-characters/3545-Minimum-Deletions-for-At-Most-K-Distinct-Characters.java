class Solution {
    public int minDeletion(String s, int k) {
        // HashMap<Character,Integer> map=new HashMap<Character,Integer>();
        // for(char c:s.toCharArray()){
        //     map.put(c,map.getOrDefault(c,0)+1);
        // }
        // if(map.size()==k) return 0;
        // int min=Integer.MAX_VALUE;
        // char ch=' ';
        // int removed=0;
        // while(k!=0){
        //     for(char c:map.keySet()){
        //         if(map.get(c)<min){
        //             min=map.get(c);
        //             ch=c;
        //         } 
        //     }
        //     removed+=map.get(ch);
        //     map.remove(ch);
        // }
        // return removed;
        int[] arr=new int[26];
        for(char ch:s.toCharArray()){
            arr[ch-'a']++;
        }
        Arrays.sort(arr);
        int removed=0;
        for(int i=0;i<26-k;i++){
            removed+=arr[i];
        }
        return removed;

    }
}