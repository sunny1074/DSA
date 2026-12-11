class Solution {
    public String truncateSentence(String s, int k) {
        String words[] = s.split(" ");

        String res = "";

        for(int i=0; i<k-1; i++){
            res = res + words[i] + " ";
        }
        res = res + words[k-1];
        return res;
    }
}
