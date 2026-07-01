class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        for(int j=0;j<k;j++){
            int last = nums[n-1];
            for(int i=n-1;i>0;i--){
                nums[i] = nums[i-1];
            }
            nums[0] = last;
        }
    }
}

// This code will fail on a large test case and give T.L.E.