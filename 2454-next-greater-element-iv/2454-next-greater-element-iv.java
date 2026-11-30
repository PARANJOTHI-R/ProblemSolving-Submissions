class Solution {
    public int[] secondGreaterElement(int[] nums) {
        int n=nums.length;
        int[] ret=new int[n];
        Arrays.fill(ret,-1);
        Stack<Integer> st1 = new Stack<>(); // used to find the first greatest element
        Stack<Integer> st2 = new Stack<>();// used to store and assign second greatest element
        
        //Not like other Next greater elemt this is RIGHT TO LEFT
        for(int i=0;i<n;i++){

            while(!st2.isEmpty() && nums[st2.peek()]<nums[i]){
                ret[st2.pop()]=nums[i];
            }

            /*The purpose of temp is to preserve the order else we can push st1 to st2 directly*/
            Stack<Integer> temp = new Stack<>(); //this is used to move elemts to find sge after finding fge
            while(!st1.isEmpty() && nums[st1.peek()]<nums[i]){
                temp.push(st1.pop());
            }
            while(!temp.isEmpty()){
                st2.push(temp.pop());// added to st2 to find sge
            }
            st1.push(i);
        }
        return ret;
    }
}