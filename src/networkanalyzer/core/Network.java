package networkanalyzer.core;

import edu.princeton.cs.algs4.SeparateChainingHashST;
import networkanalyzer.model.Device;

public class Network {
    private final SeparateChainingHashST<String, Device> devices;
    public Network(){
        devices = new SeparateChainingHashST<>();
    }
    public void addDevice(Device device){
        if (devices.contains(device.getName())){
            throw new IllegalArgumentException( "Device already exists: " + device.getName());
        }
devices.put(device.getName(), device);
    }
}
