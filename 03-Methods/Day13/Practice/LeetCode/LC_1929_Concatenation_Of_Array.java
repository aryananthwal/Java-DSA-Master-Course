class Solution {
    public int[] getConcatenation(int[] nums) {
        return getConcatenatedArray(nums);
    }

    private int[] getConcatenatedArray(int[] arr){
        int n = arr.length;
        int ans[] = new int[2*n];
        for(int i=0;i<n;i++){
            ans[i] = ans[i + n] = arr[i];
        }
        return ans;
    }
}