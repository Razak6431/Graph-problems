package Problems;

import java.util.LinkedList;
import java.util.Queue;

public class NumberOfIslands {
    public static void main(String []args){
//        int [][]graph={
//                {0,1,1,0},
//                {0,1,1,0},
//                {0,0,1,0},
//                {0,0,0,0},
//                {1,1,0,1}
//        };
        int [][]graph={
                {0,1,1,0},
                {0,1,1,0},
                {0,0,1,0},
                {0,0,0,0},
                {1,1,0,0}
        };
        int n=graph.length;
        int m=graph[0].length;
        int [][]vis=new int[n][m];
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(graph[i][j]==1 && vis[i][j]==0){
                    count++;
                    bfs(i,j,vis,n,m,graph);
                }
            }
        }

        System.out.println(count);


    }
    public static class Pair{
        int row;
        int col;
        public Pair(int r,int c){
            this.row=r;
            this.col=c;
        }
    }
    public static void bfs(int row,int col,int [][]vis,int n,int m,int [][] graph){
        vis[row][col]=1;
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(row,col));
        while(!q.isEmpty()) {
              int r=q.peek().row;
              int c=q.peek().col;
              q.remove();
            for (int delrow = -1; delrow <= 1; delrow++) {
                for (int delcol = -1; delcol <= 1; delcol++) {
                    int changerow = r + delrow;
                    int changecol = c + delcol;

                    if (changerow>=0&& changerow<n && changecol>=0 && changecol<m&& graph[changerow][changecol] == 1 && vis[changerow][changecol] == 0) {
                        vis[changerow][changecol]=1;
                        q.add(new Pair(changerow,changecol));
                    }


                }
            }
        }


    }
}
