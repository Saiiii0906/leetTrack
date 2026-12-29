class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for(int e[]: edges){
            pre[e[1]] |= 1 << e[0];
        }


        int full = (1<<n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for(int mask =0; mask < full; mask++){
            if(dp[mask] < 0) continue;

            int pos = Integer.bitCount(mask) +1;
            int left = full ^ mask;

            while(left !=0){
                int bit = left & -left;
                left ^= bit;

                int i = Integer.numberOfTrailingZeros(bit);

                if((mask & pre[i]) == pre[i]){
                    int next = mask | bit;
                    dp[next] = Math.max(dp[next], dp[mask] + pos * score[i]);
                }
            }
        }

        return dp[full];
    }
}