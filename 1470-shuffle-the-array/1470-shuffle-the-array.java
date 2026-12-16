class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[nums.length];

        int i=0, j=1;
        int k=0;

        while(i<nums.length){
            ans[i]= nums[k];
            i= i+2;
            k++; 
        }
        while(j<nums.length){
            ans[j] = nums[k];
            j = j+2;
            k++;
        } 
        return ans;
    }
}