class Solution {
    public String replaceDigits(String s) {
        if(s.length()<=1) return s;
        StringBuilder sb = new StringBuilder(s);
        for(int i=1;i<s.length();i+=2){
            int val=Integer.parseInt(sb.substring(i,i+1));
            int replace=sb.charAt(i-1)+val;
            sb.setCharAt(i,(char)replace);
        }   
        return sb.toString();
    }
}