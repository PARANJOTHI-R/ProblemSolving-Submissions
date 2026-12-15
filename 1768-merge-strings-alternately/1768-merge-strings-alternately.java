class Solution {
    public String mergeAlternately(String s1, String s2) {
        StringBuilder sb = new StringBuilder();
        int len=Math.max(s1.length(),s2.length());
        for(int i=0;i<len;i++){
            if(i<s1.length())sb.append(s1.charAt(i));
            if(i<s2.length())sb.append(s2.charAt(i));
        }
        return sb.toString();
    }
}