class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> hs=new LinkedHashMap<>();
        for(String s:arr){
            hs.put(s,hs.getOrDefault(s,0)+1);
        }
        int count=0;
        for(String s:hs.keySet()){
            if(hs.get(s)==1) count++;
            if(count==k) return s;
        }
        return "";
    }
}