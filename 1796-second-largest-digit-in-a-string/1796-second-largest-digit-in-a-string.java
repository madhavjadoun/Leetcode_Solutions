class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> map=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
            map.add(ch-'0');
        }}
        int f=-1;
        int g=-1;
        for(int num:map){
            if(num>f){
                g=f;
                f=num;
            }
            else if(num>g){
                g=num;
            }
        }
        return g;
    }
}