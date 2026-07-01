class Solution {
    public int searchInsert(int[] nums, int target) {
        int n = nums.length;
        int index = -1;
        int low = 0;
        int high = n-1;
        boolean found = false;
        while(low <= high){
            int mid = (low + high) / 2;
            if(nums[mid] == target){
                index = mid;
                found = true;
                break;
            }
            else if(target > nums[mid]){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        if(found){
            return index;
        }
        else{
            return low;  // Because insert position is genrally stored at low's index
        }
    }
}