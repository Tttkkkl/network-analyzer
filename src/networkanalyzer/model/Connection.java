package networkanalyzer.model;

public class Connection {
    private final String deviceA;
    private final String deviceB;


    public Connection(String deviceA, String deviceB){
        this.deviceA = deviceA;
        this.deviceB = deviceB;
    }
    public String getDeviceA() {
        return deviceA;
    }
    public String getDeviceB() {
        return deviceB;
    }
}