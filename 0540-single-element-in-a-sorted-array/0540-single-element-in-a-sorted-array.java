class Solution {
    public int singleNonDuplicate(int[] nums) {
        for(int i=1; i<nums.length; i++){
            if(nums[i] == nums[i-1]){
                i=i+1;
            }
            else {
                return nums[i-1];
            }
        }
        return nums[nums.length-1];
    }
}