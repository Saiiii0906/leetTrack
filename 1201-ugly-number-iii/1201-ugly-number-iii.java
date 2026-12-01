class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A=a, B=b, C=c;

        long ab = lcm(A,B);
        long bc = lcm(B,C);
        long ac = lcm(A,C);
        long abc = lcm(ab,C);

        long l=1, h=2_000_000_000L;

        while(l<h){
            long mid = l+(h-l)/2;
            long count = mid/ A+mid/ B+mid/ C-mid/ ab-mid/ bc-mid/ ac+mid/abc;
            if(count>=n){
                h=mid;
            }else{
                l=mid+1;
            }
        }
        return (int) l;
    }

    public long gcd(long x, long y){
        return y==0 ? x : gcd(y, x%y);
    }

    public long lcm(long x, long y){
        return x/gcd(x,y)*y;
    }
}