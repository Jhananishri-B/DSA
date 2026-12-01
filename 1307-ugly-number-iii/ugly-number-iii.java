class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long x=a;
        long y=b;
        long z=c;    
        long p=x;
        long q=y;
        while(q!=0){
            long t=p%q;
            p=q;
            q=t;
        }
        long ab=(x*y)/p;
        p=y;
        q=z;
        while(q!=0){
            long t=p%q;
            p=q;
            q=t;
        }
        long bc=(y*z)/p;
        p=x;
        q=z;
        while(q!=0){
            long t=p%q;
            p=q;
            q=t;
        }
        long ac=(x*z)/p;
        p=ab;
        q=z;
        while(q!=0){
            long t=p%q;
            p=q;
            q=t;
        }
        long abc=(ab*z)/p;
        long low=1;
        long high=2000000000L;
        while(low<high){
            long mid=low+(high-low)/2;
            long count=mid/x+mid/y+mid/z
                      -mid/ab-mid/bc-mid/ac
                      +mid/abc;
            if(count>=n){
                high=mid;
            }
            else{
                low=mid+1;
            }
        }
        return (int)low;
    }
}
