package networkanalyzer.analysis;

import edu.princeton.cs.algs4.DepthFirstSearch;
import networkanalyzer.core.Network;
import java.util.ArrayList;

public class FailureSimulator {
    private final Network network;
    public FailureSimulator(Network network){
        this.network = network;
    }
    public ArrayList<String> simulateFailure(String deviceA, String deviceB, String center){
        ArrayList<String> before = reachableFrom(center);
        network.removeConnection(deviceA, deviceB);
        ArrayList<String> after = reachableFrom(center);
        network.addConnection(deviceA, deviceB);
        ArrayList<String> lost = new ArrayList<>();
        for (String name :before){
            if (!after.contains(name)){
                lost.add(name);
            }
        }
        return lost;
    }
    private ArrayList<String> reachableFrom(String center){
        DepthFirstSearch dfs = new DepthFirstSearch(network.getGraph(), network.indexOf(center));
        ArrayList<String> reachable = new ArrayList<>();
        for (int v = 0; v < network.getGraph().V(); v++) {
            if (dfs.marked(v)){
                reachable.add(network.nameOf(v));
            }
        }
        return reachable;
    }

}
