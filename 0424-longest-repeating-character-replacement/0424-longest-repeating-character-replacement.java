class Solution {
    public int characterReplacement(String s, int k) {
        int l=0,maxfreq=0,max=Integer.MIN_VALUE;
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int r=0;r<s.length();r++){
            char c=s.charAt(r);
            hm.put(c,hm.getOrDefault(c,0)+1);
            maxfreq=Math.max(maxfreq,hm.get(c));
            int currlength=r-l+1;
            while(currlength-maxfreq>k){//The characters other than most freq character in the current string is greater than k i.e we cant replace charecter and make it a valid string
                hm.put(s.charAt(l),hm.getOrDefault(s.charAt(l),0)-1);
                l++;
                currlength=r-l+1;
            }
            max=Math.max(max,currlength);
                 
        }
        return max;
    }
}