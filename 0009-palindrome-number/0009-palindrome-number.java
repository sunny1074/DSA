class Solution {
    public boolean isPalindrome(int x) {
        int y = x;
        int z=0;
        int reverse = 0;
        while (x > 0){
            z = x%10;
            reverse = (reverse*10 + z);
            x =x/10;
        }
        if ( reverse == y){
            return true;
        }else{
            return false;
        }
    }
}