package RepresentaionOfGraph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFSTraversal {
    public static void main(String[] args) {
        int [][]graph={
                {1,1,0,0,0,1,0,0},
                {1,1,1,1,0,0,0,0},
                {0,1,1,0,0,0,0,0},
                {0,1,0,1,1,0,0,0},
                {0,0,0,1,1,0,1,0},
                {1,0,0,0,0,0,1,1},
                {0,0,0,0,1,1,1,0},
                {0,0,0,0,0,1,0,1}
        };

        List<List<Integer>>adj=new ArrayList<>();
        int n= graph.length;
        int m= graph[0].length;
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(graph[i][j]==1) {
                    adj.get(i).add(j);
                }
            }
        }
        System.out.println("---Adjacency List---");
        for(int i=0;i<adj.size();i++){
                System.out.println(i+"-->"+adj.get(i));

        }
        System.out.println("---------------");
        System.out.println("--BFS Traversal---");
        Queue<Integer> q=new LinkedList<>();

        boolean []vis=new boolean[n];
        q.add(0);
        vis[0]=true;
        ArrayList<Integer>list=new ArrayList<>();
        while(!q.isEmpty()){
            Integer node=q.poll();
            list.add(node);
            for(Integer it:adj.get(node)){
                if(vis[it]==false){
                    vis[it]=true;
                    q.add(it);
                }
            }
        }
        System.out.println(list);



    }
}
