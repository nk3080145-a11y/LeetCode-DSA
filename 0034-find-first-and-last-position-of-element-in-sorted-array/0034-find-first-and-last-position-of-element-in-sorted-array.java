class Solution {
    public int[] searchRange(int[] arr, int target) {
        int[] ans = new int[2];
        int idx1 = -1;
        int idx2 = -1;
        int lo = 0 , hi = arr.length-1;
        while(lo<=hi){
            int mid = lo + (hi - lo) / 2;
            if(arr[mid]==target){
                idx1 = mid;
                hi = mid - 1;
            }
            else if(arr[mid]<target){
                lo = mid + 1;
            }
            else hi = mid - 1;
        }
        lo = 0;
        hi = arr.length-1;
        while(lo<=hi){
            int mid = lo + (hi - lo) / 2;
            if(arr[mid]==target){
                idx2 = mid;
                lo = mid + 1;
            }
            else if(arr[mid]<target){
                lo = mid + 1;
            }
            else hi = mid - 1;
        }
        ans[0] = idx1;
        ans[1] = idx2;
        return ans;
    }
}