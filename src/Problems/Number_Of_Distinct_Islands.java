package Problems;
import java.util.ArrayList;
import java.util.HashSet;

public class Number_Of_Distinct_Islands {
    public static void main(String[] args) {
//        int [][] grid={
//                {1,1,0,0,0},
//                {1,1,0,0,0},
//                {0,0,0,1,1},
//                {0,0,0,1,1}
//        };
        int [][] grid={
                {1,1,0,1,1},
                {1,0,0,0,0},
                {0,0,0,1,1},
                {1,1,0,1,0}
        };
        int n=grid.length;
        int m=grid[0].length;

        HashSet<ArrayList<String>>st=new HashSet<>();
        int [][]vis=new int[n][m];
        int []delRow={0,-1,0,1};
        int [] delCol={-1,0,1,0};
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]==0 && grid[i][j]==1){
                    ArrayList<String>ls=new ArrayList<>();
                    dfs(i,j,i,j,ls,grid,vis,delRow,delCol,n,m);
                    st.add(ls);
                }
            }
        }

        System.out.println(st.size());
        System.out.println(st);


    }
    public static void dfs(int row,int col,int row1,int col1,ArrayList<String>ls,int [][]grid,int [][] vis,int []delRow,int [] delCol,int n,int m){
        vis[row][col]=1;
        ls.add(toString(row-row1,col-col1));

        for(int i=0;i<4;i++){
            int dr=row+delRow[i];
            int dc=col+delCol[i];

            if(dr>=0 && dr<n && dc>=0 && dc<m && vis[dr][dc]==0 && grid[dr][dc]==1){
                dfs(dr,dc,row1,col1,ls,grid,vis,delRow,delCol,n,m);
            }

        }



    }
    public static String toString(int r,int c){
        return Integer.toString(r)+" "+Integer.toString(c);
    }
}
