class Solution {
    public int sumFourDivisors(int[] nums) {
        int ans = 0;

        for(int num : nums){
            int count = 0, sum = 0;
            for(int i=1; i<= (int)Math.sqrt(num); i++){
                if((num % i) == 0){
                    count++;
                    sum += i;
                    int other = num/i;
                    if(other != i){
                        count++;
                        sum += other;
                    }
                }
                if(count > 4) break;
            }
            if(count == 4){
                ans += sum;
            }
        }
        return ans;
    }
}