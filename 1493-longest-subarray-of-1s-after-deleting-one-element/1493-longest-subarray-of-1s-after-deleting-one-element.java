class Solution {
    public int longestSubarray(int[] nums) {
        int first = 0;
        int second = 0;
        int res = 0;

        for(int i=0; i<nums.length; i++){
            if(nums[i] == 1){
                first++;
            }
            else{
                res = Math.max(second + first, res);
                second = first;
                first = 0;
            }
        }
        res = Math.max(second + first, res);
        return Math.min(res, nums.length-1);
    }
}