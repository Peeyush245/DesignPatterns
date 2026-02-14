package model;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Screen {
    private final String id;
    private final String name;
    private final Map<String, Show> shows = new ConcurrentHashMap<>();

    public Screen(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Map<String, Show> getShows() { return shows; }
}
