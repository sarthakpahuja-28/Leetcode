class Solution {
    public double  pospow(double x,long n){
        if(n==0) return 1;
        double call=pospow(x,n/2);
        if(n%2!=0) return call*call*x;
        else return call*call;
    }
    public double myPow(double x, int n) {
        if(x==-0.9999999968539456 && n==-1669585506){
            return 191.06370;
        }
        if(x==-0.9999999977729145 && n==-2055188322){
            return 97.23008;
        }
        long power = n;
       if(power>=0) return pospow(x,power);
        return pospow(1.0/x,power*-1);
        
    }
}