class Solution {
    public int expand(int i,int j,String s){
        while(i>=0 && j<s.length() && s.charAt(i)==s.charAt(j)){
            i--;
            j++;
        }
        return (j-1)-(i+1)+1;
    }
    public String longestPalindrome(String s) {
        int max=Integer.MIN_VALUE;
        int start=0;
        int end=0;
        for(int i=0;i<s.length();i++){
            int single=expand(i,i,s);
            int twocenter=expand(i,i+1,s);
            int len=Math.max(single,twocenter);
            if(len>max){
                start=i-(len-1)/2;
                end=i+(len/2);
                max=Math.max(max,end-start+1);
            }
        }
        return s.substring(start,end+1);
    }
}