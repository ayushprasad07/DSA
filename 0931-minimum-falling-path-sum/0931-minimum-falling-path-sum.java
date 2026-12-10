class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int dp[][] = new int[n][n];
        boolean visited[][] = new boolean[n][n];
        int min = Integer.MAX_VALUE;

        for(int i = 0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        for(int i = 0;i<n;i++){
            int a = solve(0,i,n,matrix,dp,visited);
            min = Math.min(min,a);
        }

        return min;
    }

    public static int solve(int i,int j,int n,int arr[][],int dp[][], boolean visited[][]){
        if(j>=n || j<0){
            return 1000000;
        }

        if(i==n-1){
            return arr[n-1][j];
        }


        if(visited[i][j]) return dp[i][j];

        int d = arr[i][j] + solve(i+1,j,n,arr,dp,visited);
        int dl = arr[i][j] + solve(i+1,j-1,n,arr,dp,visited);
        int dr = arr[i][j] + solve(i+1,j+1,n,arr,dp,visited);
        visited[i][j] = true;

        dp[i][j] = Math.min(d,Math.min(dl,dr));

        return dp[i][j];
    }
}