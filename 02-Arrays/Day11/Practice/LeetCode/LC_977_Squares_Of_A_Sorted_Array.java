class Solution {
    public int[] sortedSquares(int[] nums) {
        // Easy (Direct Approach)
        // int n = nums.length;
        // for(int i=0;i<n;i++){
        //     nums[i] = nums[i] * nums[i];
        // }
        // Arrays.sort(nums);
        // return nums;

        // Optimal (Two-Pointer Approach)
        int n = nums.length;
        int start = 0;
        int end = n-1;
        int ans[] = new int[n];
        while(start <= end){
            if(Math.abs(nums[start]) > Math.abs(nums[end])){
                ans[n-1] = nums[start] * nums[start];
                start++;
            }
            else{
                ans[n-1] = nums[end] * nums[end];
                end--;
            }
            n--;
        }
        return ans;
    }
}