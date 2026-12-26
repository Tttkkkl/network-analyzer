package networkanalyzer.data;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Out;
import networkanalyzer.core.Network;
import networkanalyzer.model.Connection;
import networkanalyzer.model.Device;

public class NetworkFile {

    public static void save(Network network, String fileName) {
        Out out = new Out(fileName);
        for (Device d : network.getDevices()) {
            out.println("DEVICE," + d.getName() + "," + d.getType() + "," + d.getLocation());
        }
        for (Connection c : network.getConnections()) {
            out.println("CONNECTION," + c.getDeviceA() + "," + c.getDeviceB());
        }
        out.close();
    }

    public static Network load(String fileName) {
        In in = new In(fileName);
        Network network = new Network();
        while (in.hasNextLine()) {
            String[] parts = in.readLine().split(",");
            if (parts[0].equals("DEVICE")) {
                network.addDevice(new Device(parts[1], parts[2], parts[3]));
            } else if (parts[0].equals("CONNECTION")) {
                network.addConnection(parts[1], parts[2]);
            }
        }
        in.close();
        return network;
    }
}