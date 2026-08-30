package com.onlinemovieTicketSystem;
import java.util.Objects;
import java.util.HashSet;
import java.util.Set;

public class Theater {
    private String name;
    private Set<Showtimes> showtimes;
    private String location;

    public Theater(String name, String location) {
        this.name = name;
        this.location = location;
        this.showtimes = new HashSet<>();
    }

    public void addShowtimes(Showtimes showtimes) {
        this.showtimes.add(showtimes);
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public Set<Showtimes> getShowtimes() {
        return showtimes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Theater theater = (Theater) o;
        return name.equals(theater.name) && location.equals(theater.location);
    }

    public int hashCode() {
        return Objects.hash(name, location);
    }
}
