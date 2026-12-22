class Solution {
    public void moveZeroes(int[] arr) {
        int i = 0 , j = 0;
        int n = arr.length;
        while(j<n){
            if(arr.length==1) break;
            if(arr[i]==0 && arr[j]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j++;
            }
            else if(arr[i]==0 && arr[j]==0){
                j++;
            }
            else if(i==j) j++;
            else if((arr[i]!=0 && arr[j]==0) || (arr[i]!=0 && arr[j]!=0)){
                i++;
                j++;
            }
        }
    }
}