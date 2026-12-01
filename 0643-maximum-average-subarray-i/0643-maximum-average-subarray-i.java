class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double ans = Integer.MIN_VALUE;
        double curr_sum = 0;
        for (int i=0; i<k; i++){
            curr_sum += nums[i];
        }
        ans = Math.max(curr_sum, ans);
        for(int i=k; i<n; i++){
            curr_sum += nums[i];
            curr_sum -= nums[i-k];
            ans = Math.max(curr_sum, ans);
        }
        return ans/k;
    }
}