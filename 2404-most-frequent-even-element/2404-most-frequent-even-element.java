class Solution {
    public int mostFrequentEven(int[] nums) {
        int c=0;
        int max=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int x: nums){
            if(x%2==0){
                map.put(x,map.getOrDefault(x,0)+1);
            }
        }
        if(map.size()==0){
            return -1;
        }
        int g=Integer.MAX_VALUE;
        for(int y:map.keySet()){
        if(map.get(y)>max){
            max=map.get(y);
            g=y;
        }
        else if(map.get(y)==max && y<g){
            g=y;
        }}
        return g;
    }
}