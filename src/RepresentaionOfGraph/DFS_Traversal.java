package RepresentaionOfGraph;

import java.util.ArrayList;

public class DFS_Traversal {
    public static void main(String []args){

        int [][]  graph={
                {1,1,1,0,0,0,0,0},
                {1,1,0,0,1,1,0,0},
                {1,0,1,1,0,0,1,0},
                {0,0,1,1,0,0,0,1},
                {0,1,0,0,1,0,0,0},
                {0,1,0,0,0,1,0,0},
                {0,0,1,0,0,0,1,1},
                {0,0,0,1,0,0,1,1}
        };

        int n=graph.length;
        int m=graph[0].length;

        ArrayList<Integer>list=new ArrayList<>();
        boolean []vis=new boolean[n];
        vis[0]=true;
       ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
       for(int i=0;i<n;i++){
           adj.add(new ArrayList<>());
       }
       for(int i=0;i<n;i++){
           for(int j=0;j<m;j++){
               if(graph[i][j]==1) {
                   adj.get(i).add(j);
                   //adj.get(j).add(i);
               }
           }
       }
       System.out.println(" ---Adjacency List---");
        for(int i=0;i<adj.size();i++){
            System.out.println(i+" ->"+adj.get(i));
        }
        System.out.println("------------------");

        dfs(0,vis,adj,list);

        System.out.println(list);


    }
    public static void dfs(int node, boolean []vis,ArrayList<ArrayList<Integer>>adj,ArrayList<Integer>list){
         vis[node]=true;
         list.add(node);

         for(Integer it:adj.get(node)){
             if(vis[it]==false){
                 dfs(it,vis,adj,list);
             }
         }


    }
}
