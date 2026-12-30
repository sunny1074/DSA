class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        solve(0, nums, ans);
        return ans;  
    }
    public void solve(int i, int[] nums, List<List<Integer>> ans){
       int n = nums.length;
       if ( i == n-1){
        List<Integer> temp = new ArrayList<>();
        for(int k=0; k<n; k++){
        temp.add(nums[k]);
        }
        ans.add(temp);
        return ;

       }
       for (int j=i; j<nums.length; j++){
        int temp = nums[i];
        nums[i ]= nums[j];
        nums[j] = temp;
        solve (i+1, nums, ans);
        temp = nums[i];
        nums[i ]= nums[j];
        nums[j] = temp;
       }
        
    }
}