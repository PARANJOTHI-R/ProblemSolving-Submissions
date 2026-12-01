class Solution {
    public boolean canEat(int speed,int[] arr,int h){
        int totHour=0;
        for(Integer i:arr){
            totHour+=((int)Math.ceil((double)i/speed));
            /*Another Formla without fn*/
            //totHour+=(i+speed-1)/speed
        }
        if(totHour>h) return false;
        return true;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low=1; //low need to be one not 0 as minimum eating speed is 1 not 0
        int high=Integer.MIN_VALUE;
        for(Integer i:piles){
            high=Math.max(high,i);
        }
        while(low<high){ //This condition is < not <=
            int mid=low+(high-low)/2;
            if(canEat(mid,piles,h)){
                high=mid;  // we have not done mid -1 because in this case mid is also a vaild speed but we need to find even smaller one whereas in normal binary search we do high=mid-1 as mid is not a answer
            }else{
                low=mid+1; // In this case mid is not a valid one so removed that
            }
        }
        return low;
    }
}