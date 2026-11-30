class Solution {
    public int[]nse(int[]arr){
        int n=arr.length;
        int[] ret= new int[n];
        Stack<Integer> st = new Stack<>();

        Arrays.fill(ret,n); // FILL THE ARRAY WITH ARRAY LENGHT (AS IF NO NSE FOUND HISTOGRAM CAN EXTEND TO END OF THE ARRAY)

        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]) st.pop();
            if(!st.isEmpty()) ret[i]=st.peek();
            st.push(i);
        }
        return ret;
    }
    public int[]pse(int[]arr){
        int n=arr.length;
        int[] ret= new int[n];
        Stack<Integer> st = new Stack<>();
        Arrays.fill(ret,-1); // FILL THE ARRAY WITH ARRAY -1
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]) st.pop();
            if(!st.isEmpty()) ret[i]=st.peek();
            st.push(i);
        }
        return ret;
    }
    public int largestRectangleArea(int[] arr) {
        int[]nse=nse(arr);
        int[]pse=pse(arr);
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int height=arr[i];
            int width=nse[i]-pse[i]-1;
            int area=width*height;
            maxi=Math.max(maxi,area);
        }
        return maxi;
    }
}