class Solution {
    public int arrangeCoins(int n) {
       int c=0;
       int g=1;
       while(n>=g){
        n=n-g;
        c++;
        g++;
       }
       return c;}}