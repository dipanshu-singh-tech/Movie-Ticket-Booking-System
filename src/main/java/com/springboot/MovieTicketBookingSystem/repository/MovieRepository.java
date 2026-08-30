package com.springboot.MovieTicketBookingSystem.repository;

import com.springboot.MovieTicketBookingSystem.entity.Movie;
import com.springboot.MovieTicketBookingSystem.entity.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie,Long> {

  List<Movie> findByGenre(String genre);
  List<Movie> findByLanguage(String language);
  List<Movie> findByTitleContainingIgnoreCase(String title);

}
