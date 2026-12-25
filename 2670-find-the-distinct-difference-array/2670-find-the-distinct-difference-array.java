class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        int[]prefix=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            hs.add(nums[i]);
            prefix[i]=hs.size();
        }
        hs.clear();
        for(int i=nums.length-1;i>=0;i--){
            int val=nums[i];
            nums[i]=prefix[i]-hs.size();
            hs.add(val);
        }
        return nums;
    }
}