class Solution {
    public int trap(int[] arr) {
        int n=arr.length;
        int[]prefixSum=new int[n]; 
        int[]suffixSum=new int[n];
        int p=arr[0];
        int s=arr[n-1];
        for(int i=0;i<n;i++){
            p=Math.max(p,arr[i]);
            prefixSum[i]=p;
            s=Math.max(s,arr[n-1-i]);
            suffixSum[n-1-i]=s;
        }
        int tot=0;
        for(int i=0;i<n;i++){
            if(prefixSum[i]>arr[i] && suffixSum[i]>arr[i]){
                tot+=Math.min(prefixSum[i],suffixSum[i])-arr[i];
            }
        }
        return tot;
    }
}