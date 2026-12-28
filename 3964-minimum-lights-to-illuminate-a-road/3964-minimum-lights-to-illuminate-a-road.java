class Solution {
    public int minLights(int[] arr) {
        int n = arr.length;
        int[] tr = new int[n+1];

        for(int i=0;i<n;i++){
            if(arr[i]>0){
                int s=Math.max(0,i-arr[i]);
                int e=Math.min(n-1,i+arr[i]);

                tr[s]++;
                tr[e+1]--;
            }
        }

        int count=0;
        int ans=0;
        int active=0;

        for(int i=0;i<n;i++){
            active+=tr[i];

            if(active>0){
                ans+=(count+2)/3;
                count=0;
            }else{
                count++;
            }
        }

        ans+=(count+2)/3;

        return ans;
    }
}