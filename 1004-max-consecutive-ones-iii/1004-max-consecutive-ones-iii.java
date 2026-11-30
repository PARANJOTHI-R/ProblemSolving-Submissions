class Solution {
    public int longestOnes(int[] arr, int k) {
        int l=0,zero=0,maxS=Integer.MIN_VALUE;
        for(int r=0;r<arr.length;r++){
            if(arr[r]==0) zero++;
            while(zero>k){
                if(arr[l]==0) zero--;
                l++;
            }
            maxS=Math.max(maxS,r-l+1);
        }
        return maxS;
    }
}