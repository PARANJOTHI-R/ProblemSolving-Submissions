class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        List<int[]> list= new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1 && (i==0||land[i-1][j]==0) && (j==0 ||land[i][j-1]==0)){
                    int bottom=i;
                    int right=j;
                    while(bottom+1<m && land[bottom+1][j]==1)bottom++;
                    while(right+1<n&&land[i][right+1]==1)right++;
                    list.add(new int[]{i,j,bottom,right});
                }
            }
        }
        int[][]ret=new int[list.size()][];
        for(int i=0;i<list.size();i++){
            int size=list.get(i).length;
            ret[i]=new int[size];
            for(int j=0;j<size;j++){
                ret[i][j]=list.get(i)[j];
            }
        }
        return ret;
        
    }
}