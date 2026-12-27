package networkanalyzer.app;

import edu.princeton.cs.algs4.CC;
import edu.princeton.cs.algs4.DepthFirstPaths;
import edu.princeton.cs.algs4.Graph;
import networkanalyzer.analysis.MyBreadthFirstPaths;
import networkanalyzer.core.Network;
import networkanalyzer.data.NetworkGenerator;

public class PerformanceTest {
    private static final int REPEAT = 1000;

    public static void main(String[] args) {
        measure(40, 80);
        measure(40, 80);
        measure(400, 800);
        measure(4000, 8000);
    }

    private static void measure(int devices, int connections) {
        Network network = NetworkGenerator.generate(devices, connections, 42);
        Graph graph = network.getGraph();

        long start = System.nanoTime();
        for (int i = 0; i < REPEAT; i++) {
            new MyBreadthFirstPaths(graph, 0);
        }
        long bfsTime = (System.nanoTime() - start) / REPEAT;

        start = System.nanoTime();
        for (int i = 0; i < REPEAT; i++) {
            new DepthFirstPaths(graph, 0);
        }
        long dfsTime = (System.nanoTime() - start) / REPEAT;

        start = System.nanoTime();
        for (int i = 0; i < REPEAT; i++) {
            new CC(graph);
        }
        long ccTime = (System.nanoTime() - start) / REPEAT;

        CC cc = new CC(graph);
        int connected = 0;
        start = System.nanoTime();
        for (int i = 0; i < REPEAT; i++) {
            if (cc.connected(0, i % devices)) {
                connected++;
            }
        }
        long queryTime = (System.nanoTime() - start) / REPEAT;
        
        System.out.println(devices + " devices, " + connections + " connections");
        System.out.println("  BFS: " + bfsTime + " ns");
        System.out.println("  DFS: " + dfsTime + " ns");
        System.out.println("  CC:  " + ccTime + " ns");
        System.out.println("  CC query: " + queryTime + " ns (" + connected + " connected)");
    }
}