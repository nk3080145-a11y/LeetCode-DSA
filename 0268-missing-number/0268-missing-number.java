class Solution {
    public int missingNumber(int[] arr) {
        int n = arr.length;
        int[] arr2 = new int[n+1];
        for(int i=0;i<n;i++){
            int idx = arr[i];
            arr2[idx] = 1;
        }
        int ans = -1;
        for(int i=0;i<n+1;i++){
            if(arr2[i]==0) ans = i;
        }
        return ans;
    }
}