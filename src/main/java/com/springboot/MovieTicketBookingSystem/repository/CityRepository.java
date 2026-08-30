package com.springboot.MovieTicketBookingSystem.repository;

import com.springboot.MovieTicketBookingSystem.entity.City;
import com.springboot.MovieTicketBookingSystem.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City,Long> {


}
