class Solution {
    public int unequalTriplets(int[] arr) {
        int r=0;
        for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr.length;j++){
            for(int k=0;k<arr.length;k++){
                if(0<=i && i<j && j<k && k<arr.length && arr[i]!=arr[j] && arr[i]!=arr[k] && arr[j]!=arr[k]){
                    r++;
                }}}}return r;
    }
}