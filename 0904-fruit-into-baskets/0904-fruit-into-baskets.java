class Solution {
    public int totalFruit(int[] arr) {
        int maxLen=0,l=0;
        HashMap<Integer,Integer> hm= new HashMap<>();
        for(int r=0;r<arr.length;r++){
            hm.put(arr[r],hm.getOrDefault(arr[r],0)+1);
            while(hm.size()>2){
                hm.put(arr[l],hm.get(arr[l])-1);
                if(hm.get(arr[l])<=0) hm.remove(arr[l]);
                l++;
            }
            maxLen=Math.max(maxLen,r-l+1);
        }
        return maxLen;
    }
}