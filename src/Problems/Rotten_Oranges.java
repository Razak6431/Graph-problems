package Problems;

import java.util.Queue;
import java.util.LinkedList;
public class Rotten_Oranges {
    public static void main(String []args){
//        int [][] grid={
//                {0,1,2},
//                {0,1,1},
//                {2,1,1}
//        };
        int [][] grid={
                {0,1,2},
                {0,1,1},
                {1,1,1}
        };
        int n=grid.length;
        int m=grid[0].length;
        Queue<Triple>q=new LinkedList<>();
        int [][]vis=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new Triple(i,j,0));
                }
            }
        }
        int ans=0;
        int []delRow={0,-1,0,1};
        int []delCol={-1,0,1,0};
        while(!q.isEmpty()){
            int r=q.peek().row;
            int c=q.peek().col;
            int time=q.peek().time;
            q.remove();
            ans=Math.max(time,ans);

            for(int i=0;i<4;i++){
                int dr=r+delRow[i];
                int dc=c+delCol[i];

                if(dr>=0 && dr<n && dc>=0 && dc<m && grid[dr][dc]==1 && vis[dr][dc]==0){
                    vis[dr][dc]=1;
                    q.add(new Triple(dr,dc,time+1));
                }
            }
        }
        System.out.println(ans);

    }
    public static class Triple{
        int row;
        int col;
        int time;
        public Triple(int row,int col,int time){
            this.row=row;
            this.col=col;
            this.time=time;
        }
    }
}
