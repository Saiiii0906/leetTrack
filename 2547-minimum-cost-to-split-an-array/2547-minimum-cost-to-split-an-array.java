class Solution {
    public int minCost(int[] nums, int k) {
        int n = nums.length;
        long[] dp = new long[n+1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0]=0;

        for(int i=1; i<=n; i++){
            int[] count = new int[n];
            int trim=0;

            for(int j=i-1; j>=0; j--){
                int x = nums[j];
                count[x]++;


                if(count[x] == 2){
                    trim += 2;
                }else if(count[x] > 2){
                    trim += 1;
                }

                long cand = dp[j] + k + trim;
                if(cand < dp[i]){
                    dp[i] = cand;
                }

            }
        }
        return (int)dp[n];
    }
}