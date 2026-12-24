class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int n = nums.length;

        int low = 0, high = n-1;
        int idx1 = -1, idx2 = -1;

        while(low <= high){
            int mid = (low + high)/2;

            if(nums[mid] == target){
                idx1 = mid;
                high = mid-1;
            }
            else if(nums[mid] > target){
                 high = mid-1;
            }
            else{
                 low = mid + 1;
            }
        }
         low = 0; 
         high = n-1;

        while(low <= high){
            int mid = (low + high)/2;

            if(nums[mid] == target){
                idx2 = mid;
                low = mid + 1;
            }
            else if(nums[mid] > target){
                 high = mid - 1;
            }
            else{
                 low = mid + 1;
            }
        }
        return new int[]{idx1, idx2};
    }
}