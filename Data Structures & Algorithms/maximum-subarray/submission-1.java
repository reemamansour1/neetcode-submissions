class Solution {
    public int maxSubArray(int[] nums) {
        // return the max sum

        int maxSum = nums[0];
        int curr = 0;

        for(int i = 0; i < nums.length; i++){
            
            // If what I've built so far is negative, throw it away, then add the current number.
            if(curr < 0) curr = 0;

            curr += nums[i];
            
            maxSum = Math.max(maxSum, curr);
        }

        return maxSum;

    }
}
