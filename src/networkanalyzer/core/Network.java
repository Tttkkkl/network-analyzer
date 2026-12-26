package networkanalyzer.core;

import edu.princeton.cs.algs4.SeparateChainingHashST;
import networkanalyzer.model.Device;
import networkanalyzer.model.Connection;
import java.util.ArrayList;

public class Network {
    private final SeparateChainingHashST<String, Device> devices;
    private final ArrayList<Connection> connections;
    public Network(){
        devices = new SeparateChainingHashST<>();
        connections =new ArrayList<>();
    }
    public void addDevice(Device device){
        if (devices.contains(device.getName())){
            throw new IllegalArgumentException( "Device already exists: " + device.getName());
        }
devices.put(device.getName(), device);
    }
    public void addConnection(String deviceA, String deviceB){
        if (!devices.contains(deviceA) || !devices.contains(deviceB)){
            throw new IllegalArgumentException("Device not found");
        }
        if (deviceA.equals(deviceB)){
            throw new IllegalArgumentException("A device cannot connect to itself");
        }
        connections.add(new Connection(deviceA, deviceB));

    }

}
