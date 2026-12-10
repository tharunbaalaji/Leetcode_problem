class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[]visited=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++)
        {
            if(!visited[i])
            {
               count++;
               dfs(i,visited,isConnected);
            }
        }
        return count;
        
    }
    public void dfs(int node,boolean[]visited,int[][]isConnected)
    {
        visited[node]=true;
        for(int i=0;i<isConnected.length;i++)
        {
            if(isConnected[node][i]==1 && !visited[i])
            {
                dfs(i,visited,isConnected);
            }
        }
    }
}