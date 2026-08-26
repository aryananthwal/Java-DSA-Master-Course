class Solution {
    public int[] runningSum(int[] nums) {
        return getRunningSum(nums);
    }

    private int[] getRunningSum(int prefix[]){
        int n = prefix.length;
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i] + prefix[i-1];
        }
        return prefix;
    }
}