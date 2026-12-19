class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int len=s.length();
        int tr=0;
        for(String str:words){
            int length=str.length();
            if(length>len) return false;
            if(!s.substring(tr,tr+length).equals(str)) return false;
            tr+=length;
            len-=length;
            if(len==0) return true;
        }
        return false;
    }
}