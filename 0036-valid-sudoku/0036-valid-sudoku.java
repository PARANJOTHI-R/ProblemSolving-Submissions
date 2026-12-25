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
        HashMap<Character,List<Pair>> sample= new HashMap<>();
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]=='.') continue;
                if(!sample.containsKey(arr[i][j])){
                    List<Pair> li =new ArrayList<>();
                    li.add(new Pair(i,j));
                    sample.put(arr[i][j],li);
                }else{
                    for(Pair p:sample.get(arr[i][j])) {
                        if((p.row/3)== (i/3) && (p.col/3)==(j / 3)) {
                            return false;
                        }
                        if(p.row==i || p.col==j) return false;
                    }
                    sample.get(arr[i][j]).add(new Pair(i,j));
                }
            }
        }
        return true;
    }
}