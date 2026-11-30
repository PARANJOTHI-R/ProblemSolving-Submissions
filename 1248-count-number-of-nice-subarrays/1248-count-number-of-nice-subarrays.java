class Solution {
    int support(int[] arr,int goal){
        if(goal<0) return 0;//to avoid index out of bound for negative indices
        int l=0,odd=0,cnt=0;
        for(int r=0;r<arr.length;r++){
            if(arr[r]%2==1) odd++;
            while(odd>goal){
                if(arr[l]%2==1){
                    odd--;
                }
                l++;
            }
            cnt+=(r-l+1); // calculate no of subarray valid till the index r
        }
        return cnt;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return support(nums,k)-support(nums,k-1); //exact k=atmost(k)-atmost(k-1) in sliding window approach
    }
}