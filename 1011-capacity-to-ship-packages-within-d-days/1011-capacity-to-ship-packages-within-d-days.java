class Solution {
    public boolean canShip(int capacity,int[]arr,int days){
        int totdays=1,Currload=0;
        for(int i=0;i<arr.length;i++){
            Currload+=arr[i];
            if(Currload>capacity){
                totdays++;
                Currload=arr[i];
            }
            if(totdays>days) return false;
        }
        return true;
    }
    public int shipWithinDays(int[] arr, int days) {
        int low=0;
        int high=0;
        for(Integer i : arr){
            low=Math.max(low,i); /*low is assigned to maximum of all weights in arr as if we decide a ship capacity lesser than that we cant be abled to ship that package forever capacity should always be greter or equal to maximum of all weights*/
            high+=i; /*high is set to sum of all values as if we set high as the capacity of the ship we can ship everything in one day that is the fastest answer to it cant goo beyond it.*/

            /*soo now we found a range*/
        }
        while(low<high){
            int mid=low+(high-low)/2;
            if(canShip(mid,arr,days)){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}