package Problems;
import java.util.ArrayList;
public class Bipartite_Graph {
    public static void main(String[] args) {
        int [][] graph={
                {1,1,0,0,0,0,0,0},
                {1,1,1,0,0,1,0,0},
                {0,1,1,1,0,0,0,0},
                {0,0,1,1,1,0,1,0},
                {0,0,0,1,1,1,0,0},
                {0,1,0,0,1,1,0,0},
                {0,0,0,1,0,0,1,1},
                {0,0,0,0,0,0,1,1}
        };
        int n=graph.length;
        int m=graph[0].length;
        int []color=new int[n];
        for(int i=0;i<n;i++){
            color[i]=-1;
        }
        color[0]=0;
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(graph[i][j]==1 && i!=j){
                    adj.get(i).add(j);
                }
            }
        }
        boolean ans=true;

        for(int i=0;i<n;i++){
            if(color[i]==0){
                if(dfs(i,adj,color)==false){
                    ans=false;
                    break;
                }
            }
        }

        System.out.println(ans);



    }
    public static boolean dfs(int node,ArrayList<ArrayList<Integer>>adj,int [] color){

        for(Integer it:adj.get(node)){
            if(color[it]==-1){
                color[it]=1-color[node];

                if (dfs(it, adj, color) == false) {
                    return false;
                }
            }else if(color[it]==color[node]){
                return false;
            }
        }
        return true;
    }
}
