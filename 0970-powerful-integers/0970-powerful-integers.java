class Solution {
    public List<Integer> powerfulIntegers(int x, int y, int bound) {
        HashSet<Integer> set=new HashSet<>();
        int g=0;
        int a=1;
        while(a<=bound){
            int b=1;
            while(a+b<=bound){
                g=a+b;
                set.add(g);
                if(y==1)break;
                b=b*y;
            }
            if(x==1)break;
            a=a*x;
        }
        return  new ArrayList<>(set);
    }
}