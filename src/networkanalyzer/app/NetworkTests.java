package networkanalyzer.app;

import networkanalyzer.analysis.NetworkAnalyzer;
import networkanalyzer.core.Network;
import networkanalyzer.model.Device;

public class NetworkTests {
    public static void main(String[] args) {

        testConnected();
        testShortestPath();
        testEmptyNetwork();
        testUnknownDevice();
        testDuplicateDevice();

    }

    private static void check(String testName, boolean passed) {
        if (passed) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
        }
    }

    private static void testConnected() {
        Network network = new Network();
        network.addDevice(new Device("A", "PC", "ROOM 1"));
        network.addDevice(new Device("B", "ROUTER", "ROOM 1"));
        network.addDevice(new Device("C", "PC", "ROOM 2"));
        network.addConnection("A", "B");

        NetworkAnalyzer analyzer = new NetworkAnalyzer(network);
        check("A and B are connected", analyzer.areConnected("A", "B"));
        check("A and C are not connected", !analyzer.areConnected("A", "C"));
    }

    private static void testShortestPath() {
        Network network = new Network();
        network.addDevice(new Device("A", "PC", "ROOM 1"));
        network.addDevice(new Device("B", "ROUTER", "ROOM 1"));
        network.addDevice(new Device("C", "PC", "ROOM 2"));
        network.addDevice(new Device("D", "PC", "ROOM 2"));
        network.addConnection("A", "B");
        network.addConnection("B", "C");
        network.addConnection("C", "D");
        network.addConnection("A", "D");
        NetworkAnalyzer analyzer = new NetworkAnalyzer(network);
        check("Shortest path is A to D", analyzer.shortestPath("A", "D").size() == 2);
    }

    private static void testEmptyNetwork() {
        Network network = new Network();
        NetworkAnalyzer analyzer = new NetworkAnalyzer(network);
        check("Empty network has no components", analyzer.components().size() == 0);
    }

    private static void testUnknownDevice() {
        Network network = new Network();
        network.addDevice(new Device("A", "PC", "ROOM 1"));
        NetworkAnalyzer analyzer = new NetworkAnalyzer(network);
        try {
            analyzer.shortestPath("A", "X");
            check("Unknown device gives an error", false);
        } catch (IllegalArgumentException e) {
            check("Unknown device gives an error", true);
        }
    }

    private static void testDuplicateDevice() {
        Network network = new Network();
        network.addDevice(new Device("A", "PC", "ROOM 1 "));
        NetworkAnalyzer analyzer = new NetworkAnalyzer(network);
        try {
            network.addDevice(new Device("A", "PC", "ROOM 1"));
            check("Duplicate device gives an error", false);
        } catch (IllegalArgumentException e) {
            check("Duplicate divaces gives an error", true);
        }
    }
}
