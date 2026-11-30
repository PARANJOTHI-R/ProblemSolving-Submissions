class Solution {
    int atmostFn(int[]arr,int val){
        if(val<0) return 0;// this is to aviod index out of bound for goal 0 goal-1 is -1 that is invalid to array
        int l=0,cnt=0,sum=0;
        for(int r=0;r<arr.length;r++){
            sum+=arr[r];
            while(sum>val){
                sum-=arr[l];
                l++;
            }
            cnt+=(r-l+1);
        }
        return cnt;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atmostFn(nums,goal)-atmostFn(nums,goal-1); //sliding window is not suitable for exactly k so formula is exack k=atmost(k)-atmost(k-1)
    }
}