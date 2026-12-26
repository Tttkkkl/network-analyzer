package networkanalyzer.model;

public class Device {
    private final String name;
    private final String type;
    private final String location;

    public Device(String name, String type, String location){
        this.name = name;
        this.type = type;
        this.location = location;
    }
    public String getName() {
        return name;
    }
    public String getType() {
        return type;
    }
    public String getLocation() {
        return location;
    }
    @Override
    public String toString(){
        return name + " (" +type+ ", " +location+ ")";
    }

}
