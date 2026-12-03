class Solution {
    public int maxSubArray(int[] nums) {
        // return the max sum

        int maxSum = nums[0];
        int curr = nums[0];

        for(int i = 1; i < nums.length; i++){
            
            // If what I've built so far is negative, throw it away, then add the current number.

            // start fresh or extend
            curr = Math.max(curr + nums[i], nums[i]);
            
            maxSum = Math.max(maxSum, curr);
        }

        return maxSum;

    }
}
