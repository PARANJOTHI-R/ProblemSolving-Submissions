class Solution {
    public int maxScore(int[] arr, int k) {
        int totS=0;
        for(int i=0;i<arr.length;i++){
            totS+=arr[i];
        }
        int windowSize=arr.length-k;//total elements - no of card to pick == left behind cards
        int minVal=0;
        int sum=0;
        for(int r=0;r<windowSize;r++){
            sum+=arr[r];
        }
        minVal=sum;
        for(int r=windowSize;r<arr.length;r++){
            sum+=arr[r];
            sum-=arr[r-windowSize];
            minVal=Math.min(minVal,sum);
        }
        return totS-minVal;
    }
}