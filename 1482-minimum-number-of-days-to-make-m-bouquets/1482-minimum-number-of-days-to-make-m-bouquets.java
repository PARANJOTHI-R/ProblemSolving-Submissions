class Solution {
    public boolean possible(int[]bloomday,int m,int k,int day){
        int flowers=0,bouque=0;
        for(int i=0;i<bloomday.length;i++){
            if(bloomday[i]<=day){
                flowers++;
                if(flowers==k){
                    bouque++;
                    flowers=0;
                }
            }else{
                    flowers=0;
                }
        }
        return bouque>=m;
    }
    public int minDays(int[] arr, int m, int k) {
        if ((long)m * k > arr.length)
            return -1;
        int minD=Integer.MAX_VALUE;
        int maxD=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            minD=Math.min(arr[i],minD);
            maxD=Math.max(arr[i],maxD);
        }
        while(minD<=maxD){
            int mid=minD+(maxD-minD)/2;
            if(possible(arr,m,k,mid)){
                maxD=mid-1;
            }else{
                minD=mid+1;
            }
        }
        return minD;
        
    }
}