class Solution {
    public int findNumbers(int[] nums) {
        int n = nums.length;
        int evenCount = 0;
        for(int i=0;i<n;i++){
            int count = 0;
            int temp = nums[i];
            while(temp > 0){
                count++;
                temp /= 10;
            }
            if(count % 2 == 0){
                evenCount++;
            }
        }
        return evenCount;
    }
}