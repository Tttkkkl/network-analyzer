package networkanalyzer.analysis;

import edu.princeton.cs.algs4.CC;
import edu.princeton.cs.algs4.DepthFirstPaths;  
import networkanalyzer.core.Network;
import java.util.ArrayList;

public class NetworkAnalyzer {
    private final Network network;

    public NetworkAnalyzer(Network network) {
        this.network = network;
    }

    public boolean areConnected(String deviceA, String deviceB) {
        int a = network.indexOf(deviceA);
        int b = network.indexOf(deviceB);
        CC cc = new CC(network.getGraph());
        return cc.connected(a, b);
    }

    public ArrayList<String> shortestPath(String from, String to) {
        int a = network.indexOf(from);
        int b = network.indexOf(to);
        MyBreadthFirstPaths bfs = new MyBreadthFirstPaths(network.getGraph(), a);
        ArrayList<String> path = new ArrayList<>();
        if (!bfs.hasPathTo(b)) {
            return path;
        }
        for (int v : bfs.pathTo(b)) {
            path.add(network.nameOf(v));
        }
        return path;
    }

    public ArrayList<String> dfsPath(String from, String to) {
        int a = network.indexOf(from);
        int b = network.indexOf(to);
        DepthFirstPaths dfs = new DepthFirstPaths(network.getGraph(), a);
        ArrayList<String> path = new ArrayList<>();
        if (!dfs.hasPathTo(b)) {
            return path;
        }
        for (int v : dfs.pathTo(b)) {
            path.add(network.nameOf(v));
        }
        return path;
    }
}