class Solution {
    public boolean canMake(int[]arr,int day,int m,int k){
        int flower=0, bouquet=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=day){
                flower++;
                if(flower==k){
                    bouquet++;
                    flower=0;
                }
            }else{
                flower=0;
            }
        }
        return bouquet>=m;
    }
    public int minDays(int[] arr, int m, int k) {
        if(arr.length<(long)m*k) return -1;
        int low=Integer.MAX_VALUE;
        int high=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            low=Math.min(low,arr[i]);
            high=Math.max(high,arr[i]);
        }
        while(low<high){
            int mid=low+(high-low)/2;
            if(canMake(arr,mid,m,k)){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}