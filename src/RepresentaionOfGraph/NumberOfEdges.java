package RepresentaionOfGraph;

import java.util.ArrayList;
import java.util.List;

public class NumberOfEdges {
    public static void main(String[] args) {

        int [][]graph={
                {0,0,0,1,0,0},
                {0,0,1,1,0,0},
                {0,1,0,0,1,1},
                {0,1,0,0,1,0},
                {0,0,1,1,0,1},
                {0,0,1,0,1,0}
        };

        int n=graph.length;
        int m=graph[0].length;

     //Number of edges
      for(int i=0;i<n;i++){
          for(int j=0;j<m;j++) {
              if (graph[i][j] == 1) {
                  System.out.println("(" + i + "," + j + ")");
              }
          }
      }

      //Adjacency list
        List<List<Integer>>adj=new ArrayList<>();

      //create empty lists
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        //convert matrix to adjacency list
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(graph[i][j]==1){
                    adj.get(i).add(j);
                }
            }
        }

      for(int i=0;i<n;i++){
          System.out.println(i + " -> "+ adj.get(i));
      }

    }
}
