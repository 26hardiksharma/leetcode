class Solution {
    public static boolean isSafe(char[][] board,int row,int col,char digit) {

        for(int i = 0;i<9;i++) {
            if(i != col && board[row][i] == digit) {
                return false;
            }

        }

        for(int i = 0;i<9;i++) {
            if(i != row && board[i][col] == digit) {
                return false;
            }
        }

        int startRow = (row/3)*3;
        int startCol = (col/3)*3;

        for(int i = startRow;i<startRow+3;i++) {
            for(int j = startCol;j<startCol+3;j++) {
                if((i != row || j != col) && board[i][j] == digit) {
                    
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0;i<board.length;i++) {
            for(int j = 0;j<board.length;j++) {
                if(board[i][j] == '.') continue;
                if(!isSafe(board,i,j,board[i][j])) return false;
            }
        }
        return true;
    }
}