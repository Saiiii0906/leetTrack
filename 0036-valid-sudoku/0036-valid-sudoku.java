class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean rows[][] = new boolean[9][9];
        boolean cols[][] = new boolean[9][9];
        boolean boxes[][] = new boolean[9][9];

        for(int r=0; r<9; r++){
            for(int c=0; c<9; c++){
                if(board[r][c] == '.') continue;
                int dig = board[r][c] - '1';
                int box = (r/3) * 3+c/3;

                if(rows[r][dig] ||  cols[c][dig] || boxes[box][dig]){
                    return false;
                }

                rows[r][dig] = true;
                cols[c][dig] = true;
                boxes[box][dig] = true;
            }
        }
        return true;
    }
}