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
        if (hasConnection(deviceA, deviceB)){
            throw new IllegalArgumentException("Connection already exists");
        }
        connections.add(new Connection(deviceA, deviceB));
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
    }
}


