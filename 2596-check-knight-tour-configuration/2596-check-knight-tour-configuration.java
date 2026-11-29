class Solution {
    public boolean checkValidGrid(int[][] grid) {

        if(grid[0][0] != 0) return false;
        int moves = 0;
        int curr = 0;
        int i = 0,j = 0;

        int[] dx = {-2,-2,2,2,-1,-1,1,1};
        int[] dy = {-1,1,-1,1,-2,2,-2,2};
        while(moves<grid.length*grid.length -1) {
            curr++;
            boolean flag = false;
            for(int k = 0;k<8;k++) {
                int nx = i + dx[k];
                int ny = j + dy[k];

                if(nx<0 || nx>= grid.length || ny<0 || ny>= grid.length) continue;
                if(grid[nx][ny] == curr) {
                    flag = true;
                    i = nx;
                    j = ny;
                    break;
                }

            }
            if(!flag) {
                return false;
            }
            moves++;
        }
        return true;
    }
}