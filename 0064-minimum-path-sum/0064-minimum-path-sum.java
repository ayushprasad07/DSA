class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int dp[][] = new int[n][m];

        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                dp[i][j] = -1;
            }
        }

        int count = solve(n-1,m-1,grid,dp);

        return count;
    }

    public int solve(int i,int j,int arr[][],int dp[][]){
        if(i==0 && j==0){
            return arr[0][0];
        }

        if(i<0 || j<0){
            return 1000000;
        }

        if(dp[i][j] != -1) return dp[i][j];

        int l = arr[i][j]+solve(i,j-1,arr,dp);
        int up = arr[i][j] + solve(i-1,j,arr,dp);

        dp[i][j] = Math.min(l,up);

        return dp[i][j];
    }
}