class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int[] arr= new int[nums.length];
        Arrays.fill(arr,-1);
        for(int i=(nums.length-1)*2;i>=0;i--){
            int idx=i%nums.length;
            while(!st.isEmpty() && nums[st.peek()]<=nums[idx]) st.pop();
            if(i<nums.length && !st.isEmpty()) arr[i]=nums[st.peek()];
            st.push(idx);
        }
        return arr;
    }
}