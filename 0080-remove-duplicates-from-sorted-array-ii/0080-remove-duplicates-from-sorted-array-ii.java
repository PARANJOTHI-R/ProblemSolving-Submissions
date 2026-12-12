class Solution {
    public int removeDuplicates(int[] nums) {
        int i=-1;
        HashMap<Integer,Integer> hm= new HashMap<>();
        for(int j=0;j<nums.length;j++){
            hm.put(nums[j],hm.getOrDefault(nums[j],0)+1);
            if(hm.get(nums[j])<=2){
                i++;
                nums[i]=nums[j];
            }
            else continue;
        }
        return i+1;
    }
}