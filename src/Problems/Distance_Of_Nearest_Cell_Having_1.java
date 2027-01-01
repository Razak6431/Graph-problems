package Problems;
import java.util.Queue;
import java.util.LinkedList;

import static java.util.Arrays.deepToString;

public class Distance_Of_Nearest_Cell_Having_1 {
    public static void main(String[] args) {
        int [][]grid={
                {0,0,0},
                {0,1,0},
                {1,0,1}
        };
        int n=grid.length;
        int m=grid[0].length;
        Queue<Triple>q=new LinkedList<>();
        int [][]ans=new int[n][m];
        int [][]vis=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    vis[i][j]=1;
                    q.add(new Triple(i,j,0));
                }
            }
        }
        int [] delRow={0,-1,0,1};
        int [] delCol={-1,0,1,0};
        while(!q.isEmpty()){
            int row=q.peek().row;
            int col=q.peek().col;
            int dist=q.peek().dist;
            q.remove();
            ans[row][col]=dist;

            for(int i=0;i<4;i++){
                int r=row+delRow[i];
                int c=col+delCol[i];

                if(r>=0 && r<n && c>=0 && c<m && grid[r][c]==0 && vis[r][c]==0){
                    vis[r][c]=1;
                    q.add(new Triple(r,c,dist+1));
                }
            }


        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }


    }
    public static class Triple{
        int row;
        int col;
        int dist;
        public Triple(int row, int col,int dist){
            this.row=row;
            this.col=col;
            this.dist=dist;
        }
    }
}
