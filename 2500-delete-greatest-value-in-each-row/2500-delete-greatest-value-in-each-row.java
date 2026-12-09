// class Cell {
//     int x,y;
//     int value;

//     public Cell(int x,int y) {
//         this.x= x;
//         this.y = y;
//     }

//     public int compareTo(Cell k) {
//         return Integer.compare(k.val,this.val);
//     }
// }
class Solution {
    public int deleteGreatestValue(int[][] grid) {
        int sum = 0;
        for(int step = 0;step<grid[0].length;step++) {
            int max = Integer.MIN_VALUE;
            for(int i = 0;i<grid.length;i++) {
                int localMax = Integer.MIN_VALUE;
                int x = -1;
                for(int j = 0;j<grid[0].length;j++) {
                    if(grid[i][j] == 0) continue;

                    if(grid[i][j]>localMax) {
                        localMax = grid[i][j];
                        x = j;
                    }
                }
                max = Math.max(max,localMax);
                grid[i][x] = 0;
            }
            sum +=max;
        }
        return sum;
    }
}