class Solution {
    public int getMoneyAmount(int n) {
        int[][] dp = new int[n+2][n+2];

        for(int len=2; len<=n; len++){
            for(int i=1; i+len-1<=n; i++){
                int j=i+len-1;
                int best = Integer.MAX_VALUE;
                for(int k=i; k<=j; k++){
                    int worst = k + Math.max(dp[i][k-1], dp[k+1][j]);
                    best = Math.min(best, worst);
                }

                dp[i][j] = best;
            }
        }

        return dp[1][n];
    }
}