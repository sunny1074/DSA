class Solution {
    public int countBinarySubstrings(String s) {
        int count = 0;

        int a=0, b=1;

        for(int i=1; i<s.length(); i++){
            if(s.charAt(i-1) == s.charAt(i)) b++;

            else{
                count += Math.min(a, b);
                a=b;
                b=1;
            }
        }
        return count + Math.min(a, b);
    }
}