class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i<nums.length; i++){

            // it is either the map has the key or not

            // if it does not, add it

            if(map.containsKey(target - nums[i])){
                // if it does, we'll return the target - nums[i] index and the nums[i] index
                return new int[] { map.get(target - nums[i]), i};
            }

            
            if(!map.containsKey(nums[i])){
                map.put(nums[i], i);
            }

           
           
            
        }

    return new int[]{-1,-1};
    
}
}

