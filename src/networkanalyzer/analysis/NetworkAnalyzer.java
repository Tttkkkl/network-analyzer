package networkanalyzer.analysis;

import edu.princeton.cs.algs4.CC;
import edu.princeton.cs.algs4.DepthFirstPaths;
import networkanalyzer.core.Network;
import edu.princeton.cs.algs4.Graph;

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
    public ArrayList<ArrayList<String>> components() {
        CC cc = new CC(network.getGraph());
        ArrayList<ArrayList<String>> groups = new ArrayList<>();
        for (int i = 0; i < cc.count(); i++) {
            groups.add(new ArrayList<>());
        }
        for (int v = 0; v < network.getGraph().V(); v++) {
            groups.get(cc.id(v)).add(network.nameOf(v));
        }
        return groups;
    }
    public ArrayList<String> isolatedDevices(){
        Graph graph = network.getGraph();
        ArrayList<String> isolated = new ArrayList<>();
        for (int v = 0; v < graph.V(); v++) {
            if (graph.degree(v) == 0) {
                isolated.add(network.nameOf(v));
            }
        }
        return isolated;
    }

    public ArrayList<String> mostConnectedDevices(){
        Graph graph = network.getGraph();
        int max = 0;
        for (int v = 0; v < graph.V(); v++) {
            if (graph.degree(v) > max) {
                max = graph.degree(v);
            }
        }
        ArrayList<String> result = new ArrayList<>();
        for (int v = 0; v < graph.V(); v++) {
            if (max > 0 && graph.degree(v) == max){
                result.add(network.nameOf(v));
            }
        }
        return result;
    }
}