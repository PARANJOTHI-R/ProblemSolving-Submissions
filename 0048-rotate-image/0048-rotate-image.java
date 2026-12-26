class Solution {
    public void rotate(int[][] arr) {
        //first take transpose and then do reverse every row 
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        for(int i=0;i<n;i++){
            int l=0;
            int right=n-1;
            while(l<right){
                int temp=arr[i][l];
                arr[i][l]=arr[i][right];
                arr[i][right]=temp;
                l++;
                right--;
            }
        }
    }
}