class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        Stack<Integer> st = new Stack<>();
        for(int i=nums2.length-1;i>=0;i--){ // nge
            while(!st.isEmpty() && nums2[st.peek()]<=nums2[i] ) st.pop();
            if(!st.isEmpty())hm.put(nums2[i],nums2[st.peek()]);
            st.push(i);
        }
        int[] ret= new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            if(hm.containsKey(nums1[i])) ret[i]=hm.get(nums1[i]);
            else ret[i]=-1;
        }
        return ret;
    }
}