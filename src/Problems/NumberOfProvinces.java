package Problems;

import java.util.ArrayList;

public class NumberOfProvinces {
    public static void main(String[] args) {

//        int [][]graph={
//                {1,0,1},
//                {0,1,0},
//                {1,0,1}
//        };
        int [][]graph={
                {1,1,0,0,0,0,0,0},
                {1,1,1,0,0,0,0,0},
                {0,1,1,0,0,0,0,0},
                {0,0,0,1,1,0,0,0},
                {0,0,0,1,1,1,0,0},
                {0,0,0,0,1,1,0,0},
                {0,0,0,0,0,0,1,1},
                {0,0,0,0,0,0,1,1}
        };
        int n=graph.length;
        int m=graph[0].length;
        int [] vis=new int[n];
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(graph[i][j]==1 ){
                    adj.get(i).add(j);
                }
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            if(vis[i]==0){
                dfs(i,vis,adj);
                count++;
            }
        }
        System.out.println(count);

    }
    public static void dfs(int node, int[]vis,ArrayList<ArrayList<Integer>>adj){
        vis[node]=1;
        for(Integer it:adj.get(node)){
            if(vis[it]==0){
                dfs(it,vis,adj);
            }
        }
    }
}
