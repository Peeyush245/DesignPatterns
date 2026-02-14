package model;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Theater {
    private final String id;
    private String name;
    private String location;
    // screens by id
    private final Map<String, Screen> screens = new ConcurrentHashMap<>();

    public Theater(String id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public Map<String, Screen> getScreens() { return screens; }

    public void setName(String name) { this.name = name; }
    public void setLocation(String location) { this.location = location; }
}
