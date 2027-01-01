package Problems;

import java.util.Arrays;

public class FloodFillAlgo {
    public static void main(String []args){
        int [][]image={
                {1,1,1},
                {2,2,0},
                {2,2,2}
        };
        int sr=2;
        int sc=0;
        int newColor=3;
        int initialColor=image[sr][sc];
        int [][]ans=image;
        int n=image.length;
        int m=image[0].length;
        int [][]vis=new int[n][m];
        int []delRow={0,-1,0,1};
        int []delCol={-1,0,1,0};
        dfs(sr,sc,initialColor,newColor,image,ans,vis,delRow,delCol,n,m);

        System.out.println(Arrays.deepToString(ans));



    }
    public static void dfs(int row, int col,int initialColor,int newColor,int [][] image,int [][]ans,int [][]vis,int []delRow,int []delCol,int n, int m){
        vis[row][col]=1;
        ans[row][col]=newColor;
        for(int i=0;i<4;i++){
            int r=row+delRow[i];
            int c=col+delCol[i];

            if(r>=0 && r<n && c>=0 && c<m&& vis[r][c]==0 && image[r][c]==initialColor ){
                dfs(r,c,initialColor,newColor,image,ans,vis,delRow,delCol,n,m);
            }
        }
    }
}
