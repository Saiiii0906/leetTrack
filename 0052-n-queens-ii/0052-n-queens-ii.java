class Solution {
    public int totalNQueens(int n) {
        return solve(n, 0, 0, 0, 0);
    }

    public int solve(int n, int row, int col, int d1, int d2){
        if(row == n) return 1;

        int free = ~(col | d1 | d2) & ((1 << n) - 1);
        int count=0;

        while(free != 0){
            int bit = free & -free;
            free -= bit;
            count += solve(n, row+1, col | bit, (d1 | bit) << 1, (d2 | bit) >> 1);
        }

        return count;

    }
}