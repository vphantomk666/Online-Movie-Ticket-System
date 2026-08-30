package com.onlinemovieTicketSystem;
import  java.util.Objects;
import java.time.LocalDateTime;

public class Showtimes {
    private Movies movie;
    private LocalDateTime time;
    private boolean isAvailable ;

    public Showtimes(Movies movie, LocalDateTime date) {
        this.movie = movie;
        this.isAvailable = true;
        this.time = time;
    }

    public Movies getMovie() {
        return movie;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void bookTicket() {
        if (isAvailable) {
            isAvailable = false;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Showtimes showtimes = (Showtimes) o;
        return time.equals(showtimes.time) && movie.equals(showtimes.movie) ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(movie, time);
    }
}
