package networkanalyzer.analysis;

import edu.princeton.cs.algs4.Graph;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.Stack;


public class MyBreadthFirstPaths {
    private final boolean[] marked;
    private final int [] edgeTo;
    private final int [] distTo;

    public MyBreadthFirstPaths(Graph graph, int source){
        marked =new boolean[graph.V()];
        edgeTo = new int[graph.V()];
        distTo = new int[graph.V()];
        bfs(graph, source);
        
    }

    private void bfs(Graph graph, int source) {
        Queue<Integer> queue = new Queue<>();
        marked[source] = true;
        queue.enqueue(source);
        while (!queue .isEmpty()){
            int v = queue.dequeue();
            for (int w : graph.adj(v)){
                if (!marked[w]){
                    marked[w] = true;
                    edgeTo[w] = v;
                    distTo[w] = distTo[v] + 1;
                    queue.enqueue(w);
                }
            }
        }
    }
    public boolean hasPathTo(int v){
        return marked[v];
    }
    public int distTo(int v){
        return distTo[v];
    }
    public Iterable<Integer> pathTo(int v){
        if (!hasPathTo(v)){
            return null;
        }
        Stack<Integer> path = new Stack<>();
        int x = v;
        while (distTo[x] !=0){
            path.push(x);
            x = edgeTo[x];
        }
        path.push(x);
        return path;

    }


}
