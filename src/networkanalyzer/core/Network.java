package networkanalyzer.core;

import edu.princeton.cs.algs4.SeparateChainingHashST;
import networkanalyzer.model.Device;
import networkanalyzer.model.Connection;
import java.util.ArrayList;
import edu.princeton.cs.algs4.Graph;

public class Network {
    private final SeparateChainingHashST<String, Device> devices;
    private final ArrayList<Connection> connections;
    private SeparateChainingHashST<String, Integer> indexes;
    private String[] names;
    private Graph graph;
    public Network(){
        devices = new SeparateChainingHashST<>();
        connections =new ArrayList<>();
    }
    public void addDevice(Device device){
        if (devices.contains(device.getName())){
            throw new IllegalArgumentException( "Device already exists: " + device.getName());
        }
        devices.put(device.getName(), device);
        graph = null;
    }
    public void addConnection(String deviceA, String deviceB){
        if (!devices.contains(deviceA) || !devices.contains(deviceB)){
            throw new IllegalArgumentException("Device not found");
        }
        if (deviceA.equals(deviceB)){
            throw new IllegalArgumentException("A device cannot connect to itself");
        }
        if (hasConnection(deviceA, deviceB)){
            throw new IllegalArgumentException("Connection already exists");
        }
        connections.add(new Connection(deviceA, deviceB));
        graph = null;
    }
    public boolean hasConnection(String deviceA, String deviceB){
        for (Connection c : connections){
            if (c.getDeviceA().equals(deviceA) && c.getDeviceB().equals(deviceB)) {
                return true;
            }
            if (c.getDeviceA().equals(deviceB) && c.getDeviceB().equals(deviceA)){
                return true;
            }
        }
        return false;
    }
    public void removeConnection(String deviceA, String deviceB){
        if ( !hasConnection(deviceA, deviceB)){
            throw new IllegalArgumentException("Connection not found");
        }
        for (int i=0; i< connections.size(); i++){
            Connection c = connections.get(i);
            boolean same = c.getDeviceA().equals(deviceA) && c.getDeviceB().equals(deviceB);
            boolean reversed = c.getDeviceA().equals(deviceB) && c.getDeviceB().equals(deviceA);
            if (same || reversed){
                connections.remove(i);
                graph = null;
                return;
            }

        }
    }
    public void removeDevice(String name){
        if (!devices.contains(name)){
            throw new IllegalArgumentException("Device not found");
        }
        for (int i = connections.size() - 1; i>= 0; i--){
            Connection c = connections.get(i);
            if (c.getDeviceA().equals(name) || c.getDeviceB().equals(name)){
                connections.remove(i);
            }
        }
        devices.delete(name);
        graph = null;
    }
    private void buildGraph() {
        indexes = new SeparateChainingHashST<>();
        names = new String[devices.size()];
        int next = 0;
        for (String name : devices.keys()) {
            indexes.put(name, next);
            names[next] = name;
            next++;
        }
        graph = new Graph(devices.size());
        for (Connection c : connections) {
            int a = indexes.get(c.getDeviceA());
            int b = indexes.get(c.getDeviceB());
            graph.addEdge(a, b);
        }
    }

    public Graph getGraph() {
        if (graph == null){
            buildGraph();
        }
        return graph;
    }
    public int indexOf(String name) {
        if (!devices.contains(name)) {
            throw new IllegalArgumentException("Device not found");
        }
        getGraph();
        return indexes.get(name);

    }
    public String nameOf(int index){
        getGraph();
        return names[index];
    }
    public ArrayList<Device> getDevices(){
        ArrayList<Device> list = new ArrayList<>();
        for (String name : devices.keys()){
            list.add(devices.get(name));
        }
        return list;
    }
    public ArrayList<Connection> getConnections(){
        return new ArrayList<>(connections);
    }
}


