package model;

import java.util.Objects;

public class Movie {
    private final String id;
    private String title;
    private String language;
    private int durationMinutes;

    public Movie(String id, String title, String language, int durationMinutes) {
        this.id = id;
        this.title = title;
        this.language = language;
        this.durationMinutes = durationMinutes;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public int getDurationMinutes() { return durationMinutes; }

    public void setTitle(String title) { this.title = title; }
    public void setLanguage(String language) { this.language = language; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Movie that = (Movie) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}

