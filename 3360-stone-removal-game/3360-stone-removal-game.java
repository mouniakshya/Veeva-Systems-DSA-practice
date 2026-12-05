class Solution {
    public boolean canAliceWin(int n) {
       int x=10;
       int t=1;
       while(n>=x){
        n=n-x;
        x--;
        if(t==1)
        t=0;
        else
        t=1;
       } 
       if(t==1)
       return false;
       else 
       return true;
    }
}