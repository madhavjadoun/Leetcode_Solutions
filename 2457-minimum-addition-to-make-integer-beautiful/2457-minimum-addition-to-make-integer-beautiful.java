class Solution {
    private long sum(long m){
        long g=0;
        while(m>0){
            g+=m%10;
            m=m/10;
        }
        return g;
    }
    public long makeIntegerBeautiful(long n, int target) {
        long p=n;
        long b=1;
        while(sum(n)>target){
            n=n/10+1;
            b*=10;
        }
        return n*b-p;}}