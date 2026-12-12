class Solution {
    public int hIndex(int[] arr) {
        Arrays.sort(arr);
        return Math.min(arr.length,arr[arr.length/2]);
    }
}