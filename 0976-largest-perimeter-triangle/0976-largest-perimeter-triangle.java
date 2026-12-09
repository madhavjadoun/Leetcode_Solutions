class Solution {
    public int largestPerimeter(int[] nums) {
        int p=0;
        Arrays.sort(nums);
        for(int i=nums.length-1;i>=2;i--){
            int a=nums[i];
            int b=nums[i-1];
            int c=nums[i-2];
            if(a+b>c && b+c>a && c+a>b){
                p=Math.max(p,a+b+c);
                break;
            }
        }
        return p;
    }
}