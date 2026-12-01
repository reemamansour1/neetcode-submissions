class Solution {
    public int maxSubArray(int[] nums) {

        // max is nums[0] in case there is - vals
        int max = nums[0];
        int curr = 0;

        for(int i : nums){
            curr = Math.max(curr, 0);
            curr = i + curr; 
            max = Math.max(max, curr);
        }
        return max;
        

        
    }
}
