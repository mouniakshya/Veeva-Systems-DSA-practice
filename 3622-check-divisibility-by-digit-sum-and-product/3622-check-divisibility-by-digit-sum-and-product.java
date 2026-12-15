class Solution {
    public boolean checkDivisibility(int n) {
        int s=0;
        int m=1;
        int k=n;
        while(n!=0){
            int a=n%10;
            s=s+a;
            m=m*a;
            n=n/10;
        }
        int z=s+m;
        if(k%z==0)
        return true;
        else
        return false;

    }
}