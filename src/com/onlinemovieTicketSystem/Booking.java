package com.onlinemovieTicketSystem;

public class Booking {
    private Movies movies;
    private Showtimes showtimes;
    private String customerName;

    public Booking(Movies movies, Showtimes showtimes, String customerName) {
        this.movies = movies;
        this.showtimes = showtimes;
        this.customerName = customerName;
    }

    public Movies getMovies() {
        return movies;
    }

    public Showtimes getShowtimes() {
        return showtimes;
    }

    public String getCustomerName() {
        return customerName;
    }

}
