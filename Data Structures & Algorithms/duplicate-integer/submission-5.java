class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> uniqNum = new HashSet<>();
        
        for(int i=0; i<nums.length; i++)
        {
            if(uniqNum.contains(nums[i])==true){
                return true;
            }
            uniqNum.add(nums[i]);
        }
        return false;
    }
}