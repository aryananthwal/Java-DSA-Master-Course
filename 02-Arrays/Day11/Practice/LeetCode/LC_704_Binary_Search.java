class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int index = -1;
        int low = 0;
        int high = n-1;
        while(low <= high){
            int mid = (low + high) / 2;
            if(nums[mid] == target){
                index = mid;
                break;
            }
            else if(target > nums[mid]){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return index;
    }
}