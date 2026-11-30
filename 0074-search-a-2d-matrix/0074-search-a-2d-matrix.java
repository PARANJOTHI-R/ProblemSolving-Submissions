class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r=matrix[0].length,c
        =matrix.length,low=0;
        int high=r*c-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int i=mid/r;
            int j=mid%r;
            if(matrix[i][j]==target) return true;
            if(matrix[i][j]>target) high=mid-1;
            else low=mid+1;
        }
        return false;
    }
}