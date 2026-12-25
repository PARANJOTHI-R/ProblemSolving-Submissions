class Pair{
    int row;
    int col;
    Pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public boolean isValidSudoku(char[][] arr) {
        HashMap<Integer,HashMap<Character,Integer>> hm = new HashMap<>();
        HashMap<Character,List<Pair>> sample= new HashMap<>();
        for(int i=0;i<arr.length;i++){
            HashMap<Character,Integer> temp= new HashMap<>();
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]=='.') continue;
                if(!sample.containsKey(arr[i][j])){
                    List<Pair> li =new ArrayList<>();
                    li.add(new Pair(i,j));
                    sample.put(arr[i][j],li);
                }else{
                    for(Pair p : sample.get(arr[i][j])) {
                        if ((p.row / 3) == (i / 3) && (p.col / 3) == (j / 3)) {
                            return false;
                        }
                    }
                    sample.get(arr[i][j]).add(new Pair(i,j));
                }
                temp.put(arr[i][j],temp.getOrDefault(arr[i][j],0)+1);
                if(temp.get(arr[i][j])>1) return false;
                if(!hm.containsKey(j)){
                    HashMap<Character,Integer> add = new HashMap<>();
                    add.put(arr[i][j],1);
                    hm.put(j,add);
                }else{
                    hm.get(j).put(arr[i][j],hm.get(j).getOrDefault(arr[i][j],0)+1);
                    if(hm.get(j).get(arr[i][j])>1) return false;
                }
            }
        }
        return true;
    }
}