class Solution {
    public boolean canAliceWin(int n) {
        return helperAlice(n,10);
    }
    public boolean helperAlice(int n,int count){
        if(n>=count && (n-count)<(count-1)){
            return true;

        }
        else if (n<count){
            return false;
        }
        return helperAlice(n-count-(count-1),count-2);

    }
}