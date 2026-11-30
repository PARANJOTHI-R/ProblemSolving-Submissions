class Solution {
    public int maxScore(int[] arr, int k) {
        //we must k card with maximum sum , we can chose card from either begining or end 
        //key idea is the cards other than the choosen cards are always consecutive in the middle (so choose sliding window)n-k cards in middle 
        //set window size to n-k and find sum of it and move the window we need min val for that as if this i.e left behind card sum is small than choosen sum is big thats the logic 
        int n=arr.length,totS=0,sum=0,minVal=0;
        int windowSize=n-k;
        for(int i=0;i<windowSize;i++) sum+=arr[i];
        minVal=sum;//first window sum 
        totS=sum;
        for(int i=windowSize;i<n;i++){
            totS+=arr[i];
            sum+=arr[i];
            sum-=arr[i-windowSize];
            minVal=Math.min(minVal,sum);
        }
        return totS-minVal;

    }
}