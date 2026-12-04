class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        int c=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(map.size()==k){
            return 0;
        }
        else if(map.size()>k){
            while(map.size()>k){
            int min=Integer.MAX_VALUE;
            char deleteChar=' ';
            for(char ch:map.keySet()) {
                if(map.get(ch)<min) {
                    min=map.get(ch);
                    deleteChar=ch;
    }
}
map.remove(deleteChar);
c=c+min;
        }}
        else{
            return 0;
        }
        return c;
    }
}