class Solution {
    public int countHomogenous(String s) {
        int MOD = 1_000_000_007;
        int str = 0, ans = 0;

        for(int i=0; i<s.length(); i++){
            if(i>0 && s.charAt(i) == s.charAt(i-1)){
                str++;
            }else{
                str = 1;
            }

            ans = (ans + str) % MOD;
        }

        return ans;
    }
}