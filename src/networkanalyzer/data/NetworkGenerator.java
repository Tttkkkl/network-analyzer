package networkanalyzer.data;

import java.util.Random;
import networkanalyzer.core.Network;
import networkanalyzer.model.Device;

public class NetworkGenerator {
    private static final String[] TYPES = {"Router", "Switch", "Server", "Computer"};
    private static final String[] LOCATIONS = {"Istanbul", "Ankara", "Izmir", "Bursa"};

    public static Network generate(int deviceCount, int connectionCount, long seed) {
        Random random = new Random(seed);
        Network network = new Network();
        for (int i = 1; i <= deviceCount; i++) {
            String type = TYPES[random.nextInt(TYPES.length)];
            String location = LOCATIONS[random.nextInt(LOCATIONS.length)];
            network.addDevice(new Device("D" + i, type, location));
        }
        int added = 0;
        while (added < connectionCount) {
            String a = "D" + (random.nextInt(deviceCount) + 1);
            String b = "D" + (random.nextInt(deviceCount) + 1);
            if (!a.equals(b) && !network.hasConnection(a, b)) {
                network.addConnection(a, b);
                added++;
            }
        }
        return network;
    }
}

