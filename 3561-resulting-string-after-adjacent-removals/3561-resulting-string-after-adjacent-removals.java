class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(char c:s.toCharArray()){
            if(!st.isEmpty()){
                int val=Math.abs(c-st.peek());
                if(val==1||val==25){
                    st.pop();
                }else{
                    st.push(c);
                }
            }else st.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb=sb.reverse();
        return sb.toString();
    }
}