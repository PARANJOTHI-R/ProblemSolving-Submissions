class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> hm = new HashMap();
        for(Integer i:bulbs){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        for(Integer i:hm.keySet()){
            if(hm.get(i)%2==1) list.add(i);
        }
        Collections.sort(list);
        return list;
    }
}