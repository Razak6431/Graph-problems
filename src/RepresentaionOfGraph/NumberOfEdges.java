package RepresentaionOfGraph;

public class MatrixRep {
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

      for(int i=0;i<n;i++){
          for(int j=0;j<m;j++){
              System.out.println("("+i+","+j+")");
          }
      }

    }
}
