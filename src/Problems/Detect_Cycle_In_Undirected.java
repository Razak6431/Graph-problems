package Problems;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
public class Detect_Cycle_In_Undirected {
    public static void main(String []args){
//        int [][]graph={
//                {1,1,1,0,0,0,0},
//                {1,1,0,0,1,0,0},
//                {1,0,1,1,0,1,0},
//                {0,0,1,1,0,0,0},
//                {0,1,0,0,1,0,1},
//                {0,0,1,0,0,1,1},
//                {0,0,0,0,1,1,1}
//        };

        int [][]graph={
                {1,1,0,0,0,0,0},
                {1,1,0,0,1,0,0},
                {0,0,1,1,0,1,0},
                {0,0,1,1,0,0,0},
                {0,1,0,0,1,0,1},
                {0,0,1,0,0,1,1},
                {0,0,0,0,1,1,1}
        };


        int v=graph.length;
        int m=graph[0].length;
        boolean ans=false;
        boolean vis[]=new boolean[v];
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<v;i++){
            for(int j=0;j<m;j++){
               if(graph[i][j]==1 && i!=j){
                   adj.get(i).add(j);

               }
            }
        }
        for(int i=0;i<v;i++){
            if(vis[i]==false) {
                if (isCycle(i, adj, vis, v) == true) {
                    ans = true;
                    break;
                }

            }
        }

        System.out.println(ans);


    }
    public static boolean isCycle(int node,ArrayList<ArrayList<Integer>>adj,boolean []vis,int v){

        Queue<Pair>q=new LinkedList<>();
        q.add(new Pair(node,-1));
         vis[node]=true;

         while(!q.isEmpty()){
             int n=q.peek().child;
             int p=q.peek().parent;
             q.remove();

             for(Integer it:adj.get(n)){
                 if(vis[it]==false){
                     vis[it]=true;
                     q.add(new Pair(it,n));
                 }else if(it!=p){
                     return true;
                 }
             }


         }
         return false;

    }
    public static class Pair{
        int child;
        int parent;

        public Pair(int child,int parent){
            this.child=child;
            this.parent=parent;
        }
    }
}
