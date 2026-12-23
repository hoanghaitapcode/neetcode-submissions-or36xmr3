class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer>duplicate = new HashMap<>();
        for(int i =0;i<nums.length;i++) {
            if (duplicate.containsKey(nums[i])) {
                return true;
            } 
            duplicate.put(nums[i],nums[i]);
        }
        return false;
    }
}