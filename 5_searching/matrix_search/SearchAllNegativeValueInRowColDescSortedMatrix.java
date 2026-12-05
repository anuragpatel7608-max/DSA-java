// 1351. Count Negative Numbers in a Sorted Matrix

class Solution {
    public int countNegatives(int[][] grid) {
        int m =grid.length,n=grid[0].length,count=0;
        int r=0,c=n-1;
        while(r < m && c>=0){
            if(grid[r][c] < 0){
                count += (m-r);
                c--;
            }else if(grid[r][c] >=0){
                r++;
            }
        }
        return count;
    }
}