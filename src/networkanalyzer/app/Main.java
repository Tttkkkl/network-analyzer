package networkanalyzer.app;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import edu.princeton.cs.algs4.Graph;
import networkanalyzer.analysis.FailureSimulator;
import networkanalyzer.analysis.NetworkAnalyzer;
import networkanalyzer.core.Network;
import networkanalyzer.data.NetworkFile;
import networkanalyzer.data.NetworkGenerator;
import networkanalyzer.model.Device;


public class Main {
    private static final String FILE = "data/network.txt";
    private static final Scanner scanner = new Scanner(System.in);
    private static Network  network;
    private static NetworkAnalyzer analyzer;

    public static void main (String[] args){
        if (!new File (FILE).exists()){
            new File("data").mkdir();
            NetworkFile.save(NetworkGenerator.generate(40, 80, 42), FILE);
        }
        network = NetworkFile.load(FILE);
        analyzer = new NetworkAnalyzer(network);

        String choice = "";
        while (!choice.equals("0")){
            printMenu();
            choice = ask("choice");
            try {
                run(choice);
            }catch (IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            }


        }
    }
    private static void printMenu(){
        System.out.println();
        System.out.println("1. List devices");
        System.out.println("2. Find shortest path");
        System.out.println("3. Compare BFS and DFS");
        System.out.println("4. Check connection");
        System.out.println("5. Show components");
        System.out.println("6. Simulate connection failure");
        System.out.println("7. Show topology");
        System.out.println("8. Connectivity report");
        System.out.println("9. Add device");
        System.out.println("10. Remove device");
        System.out.println("11. Add connection");
        System.out.println("12. Remove connection");
        System.out.println("13. Save network");
        System.out.println("0. Exit");
    }
    private static void run(String choice){
        switch (choice){
            case "1" -> listDevices();
            case "2" -> findPath();
            case "3" -> comparePaths();
            case "4" -> checkConnection();
            case "5" -> showComponents();
            case "6" -> simulateFailure();
            case "7" -> showTopology();
            case "8" -> showReport();
            case "9" -> addDevice();
            case "10" -> removeDevice();
            case "11" -> addConnection();
            case "12" -> removeConnection();
            case "13" -> saveNetwork();
            case"0" -> System.out.println("Bye !");
            default -> System.out.println("Unknown choice");
        }
    }
    private static String ask(String question){
        System.out.println(question + ":");
        return scanner.nextLine().trim();
    }
    private static void listDevices(){
        for (Device d : network.getDevices()){
            System.out.println(d);
        }
    }
    private static void findPath(){
        String from = ask("From");
        String to = ask("To");
        ArrayList<String> path = analyzer.shortestPath(from, to);
        if (path.isEmpty()){
            System.out.println("No path Found");
        }else {
            System.out.println(String.join("->", path));
            System.out.println("Steps " + (path.size()- 1));
        }
    }

    private static void comparePaths() {
        String from = ask("From");
        String to = ask("To");
        System.out.println("BFS: " + analyzer.shortestPath(from, to));
        System.out.println("DFS: " + analyzer.dfsPath(from, to));
    }

    private static void checkConnection() {
        boolean connected = analyzer.areConnected(ask("First device"), ask("Second device"));
        System.out.println(connected ? "Connected" : "Not connected");
    }

    private static void showComponents() {
        ArrayList<ArrayList<String>> groups = analyzer.components();
        System.out.println("Number of components: " + groups.size());
        for (ArrayList<String> group : groups) {
            System.out.println(group.size() + " devices: " + group);
        }
    }

    private static void simulateFailure() {
        String a = ask("First end of the cable");
        String b = ask("Second end of the cable");
        String center = ask("Main device");
        ArrayList<String> lost = new FailureSimulator(network).simulateFailure(a, b, center);
        System.out.println(lost.isEmpty() ? "No device is lost" : "Lost devices: " + lost);
    }

    private static void showTopology() {
        Graph graph = network.getGraph();
        for (int v = 0; v < graph.V(); v++) {
            String line = network.nameOf(v) + ":";
            for (int w : graph.adj(v)) {
                line = line + " " + network.nameOf(w);
            }
            System.out.println(line);
        }
    }

    private static void showReport() {
        System.out.println("Devices: " + network.getDevices().size());
        System.out.println("Connections: " + network.getConnections().size());
        System.out.println("Isolated devices: " + analyzer.isolatedDevices());
        System.out.println("Most connected devices: " + analyzer.mostConnectedDevices());
        showComponents();
    }

    private static void addDevice() {
        String name = ask("Name");
        String type = ask("Type");
        String location = ask("Location");
        if (name.isEmpty() || type.isEmpty() || location.isEmpty()) {
            throw new IllegalArgumentException("Name, type and location cannot be empty");
        }
        if ((name + type + location).contains(",")) {
            throw new IllegalArgumentException("Commas are not allowed");
        }
        network.addDevice(new Device(name, type, location));
        System.out.println("Device added");
    }

    private static void removeDevice() {
        network.removeDevice(ask("Name"));
        System.out.println("Device removed");
    }

    private static void addConnection() {
        network.addConnection(ask("First device"), ask("Second device"));
        System.out.println("Connection added");
    }

    private static void removeConnection() {
        network.removeConnection(ask("First device"), ask("Second device"));
        System.out.println("Connection removed");
    }

    private static void saveNetwork() {
        NetworkFile.save(network, FILE);
        System.out.println("Network saved");
    }
}
