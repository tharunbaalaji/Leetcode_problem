class Pair
{
    int first;
    int second;
    Pair(int first,int second)
    {
        this.first=first;
        this.second=second;
    }
}
class Solution {
    public int numIslands(char[][] grid) {
       boolean[][]visited=new boolean[grid.length][grid[0].length];
       int island=0;
       for(int i=0;i<grid.length;i++)
       {
        for(int j=0;j<grid[0].length;j++)
        {
            if(grid[i][j]=='1'&&!visited[i][j])
            {
                island++;
                bfs(i,j,visited,grid);
            }
        }
       }
       return island;
        
    }
    public void bfs(int row,int col,boolean[][]visited,char[][]grid)
    {
        Queue<Pair>q=new LinkedList<>();
        q.offer(new Pair(row,col));
        visited[row][col]=true;
        while(!q.isEmpty())
        {
            int r=q.peek().first;
            int c=q.peek().second;
            q.poll();
            
            for(int delrow=-1;delrow<=1;delrow++)
            {
                for(int delcol=-1;delcol<=1;delcol++)
                {
                    if(Math.abs(delrow)+Math.abs(delcol)==1)
                    {
                    int neighbour_row=r+delrow;
                    int neighbour_col= c+delcol;
                    if(neighbour_row>=0 && neighbour_row<grid.length && neighbour_col>=0 && neighbour_col<grid[0].length &&grid[neighbour_row][neighbour_col]=='1' && !visited[neighbour_row][neighbour_col])
                    {
                        visited[neighbour_row][neighbour_col]=true;
                        q.offer(new Pair(neighbour_row,neighbour_col));
                    }
                    }
                }
            }
        }

    }
    
}