package com.onlinemovieTicketSystem;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;

public class MovieTicketBookingSystem {

    private List<Movies> movies = new CopyOnWriteArrayList<>();
    private Set<Theater> theaters = new CopyOnWriteArraySet<>();
    private Map<Theater, List<Showtimes>> theaterShowtimes = new ConcurrentHashMap<>();
    private List<Booking> bookings = new CopyOnWriteArrayList<>();


    public void addMovie(Movies movie) {
        movies.add(movie);
    }


    public void addTheater(Theater theater) {
        theaters.add(theater);

        // FIX: Use thread-safe list
        theaterShowtimes.put(theater, new CopyOnWriteArrayList<>());
    }


    public void addShowtimes(Theater theater, Showtimes showtime) {

        // FIX: get the particular theater, not the whole set
        theaterShowtimes.get(theater).add(showtime);
    }


    public void bookingTicket(
            Movies movie,
            Showtimes showtime,
            String customerName) {

        if (showtime.isAvailable()) {

            showtime.bookTicket();

            bookings.add(
                    new Booking(
                            movie,
                            showtime,
                            customerName
                    )
            );

            System.out.println(
                    "Booking successful for " + customerName
            );
        }
        else {
            System.out.println(
                    "The movies are not available"
            );
        }
    }


    public List<Movies> searchMoviesByName(String name) {

        List<Movies> result = new ArrayList<>();

        for (Movies movie : movies) {

            if (movie.getName().equals(name)) {
                result.add(movie);
            }
        }

        return result;
    }


    public void sortMovies() {
        Collections.sort(movies);
    }


    public List<Showtimes> searchByShowtime(
            Movies movie,
            Theater theater) {

        List<Showtimes> result = new ArrayList<>();

        // FIX: avoid NullPointerException
        List<Showtimes> showtimes = theaterShowtimes.get(theater);

        if (showtimes == null) {
            return result;
        }

        for (Showtimes showtime : showtimes) {

            if (showtime.getMovie().equals(movie)) {
                result.add(showtime);
            }
        }

        return result;
    }


    public static void main(String[] args) {

        MovieTicketBookingSystem system =
                new MovieTicketBookingSystem();


        Movies movie1 =
                new Movies(
                        "Inception",
                        "Sci-Fi",
                        148
                );

        Movies movie2 =
                new Movies(
                        "The Dark Knight",
                        "Action",
                        152
                );


        system.addMovie(movie1);
        system.addMovie(movie2);


        // Create theaters
        Theater theater1 =
                new Theater(
                        "IMAX Theater",
                        "City Center"
                );

        Theater theater2 =
                new Theater(
                        "Regal Cinemas",
                        "Downtown"
                );


        system.addTheater(theater1);
        system.addTheater(theater2);


        // Create showtimes
        Showtimes showtime1 =
                new Showtimes(
                        movie1,
                        LocalDateTime.of(
                                2025,
                                6,
                                10,
                                19,
                                30
                        )
                );

        Showtimes showtime2 =
                new Showtimes(
                        movie2,
                        LocalDateTime.of(
                                2025,
                                6,
                                10,
                                21,
                                30
                        )
                );


        system.addShowtimes(
                theater1,
                showtime1
        );

        system.addShowtimes(
                theater2,
                showtime2
        );


        system.bookingTicket(
                movie1,
                showtime1,
                "Vivek"
        );


        // Searching and sorting movies
        List<Movies> searchResults =
                system.searchMoviesByName("Inception");

        System.out.println(
                "Search Results: " + searchResults
        );


        system.sortMovies();

        System.out.println(
                "Sorted Movies: " + system.movies
        );
    }
}