class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int dp[][] = new int[n][n];
        boolean[][] visited = new boolean[n][n];

        for(int i = 0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        int count = solve(0,0,n,triangle,dp,visited);


        return count;
    }

    public static int solve(int i,int j,int n,List<List<Integer>> arr,int dp[][],boolean visited[][]){
        if(i==n-1){
            return arr.get(i).get(j);
        }

        if(visited[i][j]) return dp[i][j];

        int low = arr.get(i).get(j) + solve(i+1,j,n,arr,dp,visited);
        int dlow = arr.get(i).get(j) + solve(i+1,j+1,n,arr,dp,visited);
        visited[i][j] = true;

        dp[i][j] = Math.min(low,dlow);

        return dp[i][j];
    }
}