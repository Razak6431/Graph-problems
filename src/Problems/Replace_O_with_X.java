package Problems;
import java.util.Queue;
import java.util.LinkedList;
public class Replace_O_with_X {
    public static void main(String[] args) {
//        char [][] mat={
//                {'X','X','X','X','X'},
//                {'X','O','O','X','O'},
//                {'X','X','O','X','O'},
//                {'X','O','X','O','X'},
//                {'O','O','X','X','X'}
//        };

        char [][] mat={
                {'X','X','X','X','X'},
                {'X','O','X','X','X'},
                {'X','O','O','X','X'},
                {'X','O','X','X','X'},
                {'X','X','X','O','O'}
        };

        int n=mat.length;
        int m=mat[0].length;
        int [][] vis=new int[n][m];
        Queue<Pair>q=new LinkedList<>();

        for(int i=0;i<n;i++){
           if(mat[0][i]=='O'){
               vis[0][i]=1;
               q.add(new Pair(0,i));
           }
           if(mat[n-1][i]=='O'){
               vis[n-1][i]=1;
               q.add(new Pair(n-1,i));
           }
        }
        for(int i=0;i<n;i++){
            if(mat[i][0]=='O'){
                vis[i][0]=1;
                q.add(new Pair(i,0));
            }
            if(mat[i][n-1]=='O'){
                vis[i][n-1]=1;
                q.add(new Pair(i,n-1));
            }
        }





        char [][]ans=new char[n][m];

        int []delRow={0,-1,0,1};
        int []delCol={-1,0,1,0};

        while(!q.isEmpty()){
            int row=q.peek().row;
            int col=q.peek().col;
            q.remove();

            for(int i=0;i<4;i++){
                int dr=row+delRow[i];
                int dc=col+delCol[i];

                if(dr>=0 && dr<n && dc>=0 && dc<m && mat[dr][dc]=='O' && vis[dr][dc]==0){
                    vis[dr][dc]=1;
                    q.add(new Pair(dr,dc));
                }

            }

        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]==1){
                    ans[i][j]='O';
                }else{
                    ans[i][j]='X';
                }
            }
        }

        //output
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }



    }
    public static class Pair{
        int row;
        int col;
        public Pair(int r, int c){
            this.row=r;
            this.col=c;
        }
    }
}
