class Solution {
    public int minimumBuckets(String arr) {
        int count=0;
        StringBuilder sb = new StringBuilder(arr);
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)!='H') continue; //Skip standing on Non 'H' as we wrote conditions when we stand on a hamsters place
            if(i>0 && sb.charAt(i-1)=='B') continue; //skip when already serverd by left bucket
            
            //prefer to add bucked at right first as it can serve 2 Hamsters maybe
            if(i+1<sb.length() && sb.charAt(i+1)=='.'){
                sb.setCharAt(i+1,'B');
                count++;
            }else if(i>0 && sb.charAt(i-1)=='.'){
                sb.setCharAt(i-1,'B');
                count++;
            }else{
                return -1;
            }
        }
        return count;
    }
}