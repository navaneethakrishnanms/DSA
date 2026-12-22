class Solution {
    class pairs{
        int r;
        int c;
        pairs(int r,int c){
            this.r=r;
            this.c=c;
        }
    }
    
    int count=0;
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int [][] vis=new int[m][n];

        Queue<pairs> q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.offer(new pairs(i,j));
                    vis[i][j]=1;                     
                }if(grid[i][j]==1){
                    count++;
                }
            }
        }int[]drow={-1,0,1,0};
        int[]dcol={0,1,0,-1};
        int l=0;
        if (count == 0) return 0;
        while(!q.isEmpty()){
            l++;
            int s=q.size();
            for(int i=0;i<s;i++){
                int row=q.peek().r;
                int col=q.peek().c;
                q.poll();
                for(int d=0;d<4;d++){
                   int nrow=row+drow[d];
                   int ncol=col+dcol[d];
                    if(nrow>=0 && nrow<=m-1 && ncol>=0 && ncol<=n-1 && grid[nrow][ncol]==1 && vis[nrow][ncol]==0){
                        q.offer(new pairs(nrow,ncol));
                        vis[nrow][ncol]=1;
                        count--;
                    }
                }
            }
        }return count==0?l-1:-1;
    }
}