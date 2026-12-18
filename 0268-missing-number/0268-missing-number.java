class Solution {
    public int missingNumber(int[] arr) {
        int n = arr.length;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum += arr[i];
        }
        int totalSum;
        if(n%2!=0) totalSum = n * ((n+1)/2);
        else totalSum = n*(n/2) + (n/2);
        return totalSum - sum;
    }
}