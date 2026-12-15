class Solution {
    public String mergeAlternately(String s1, String s2) {
        StringBuilder sb = new StringBuilder();
        int len=Math.min(s1.length(),s2.length());
        int ptr=0;
        int ptr1=0;
        for(int i=0;i<len*2;i++){
            if(i%2==0){
                sb.append(s1.charAt(ptr++));
            }
            else{
                sb.append(s2.charAt(ptr1++));
            }
        }
        while(ptr<s1.length()) sb.append(s1.charAt(ptr++));
        while(ptr1<s2.length()) sb.append(s2.charAt(ptr1++));
        return sb.toString();
    }
}