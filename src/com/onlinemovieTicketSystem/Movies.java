package com.onlinemovieTicketSystem;
import java.util.Objects;
public  class Movies implements Comparable<Movies> {
    private String name;
    private String genre;
    private int duration;

    public Movies(String name, String genre, int duration) {
        this.name = name;
        this.genre = genre;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }
    public String getGenre() {
        return genre;
    }
    public int getDuration() {
        return duration;
    }



    @Override
    public int compareTo(Movies o) {
        return this.getName().compareTo(o.getName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Movies movies = (Movies) o;
        return name.equals(movies.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Movie{name=" + name + ", genre=" + genre + ", duration=" + duration + "}";
    }
}
