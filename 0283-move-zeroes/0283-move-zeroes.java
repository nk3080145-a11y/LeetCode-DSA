class Solution {
    public void moveZeroes(int[] arr) {
        int n = arr.length;
        int i = 0;
        int count = 0;
        while(i<n-1-count){
            if(arr[i]==0){
                for(int j=i;j<n-1;j++){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
                count++;
            }
            if(arr[i]!=0) i++;
        }
    }
}