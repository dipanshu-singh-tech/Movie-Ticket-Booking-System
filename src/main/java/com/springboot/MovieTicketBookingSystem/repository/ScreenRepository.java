package com.springboot.MovieTicketBookingSystem.repository;

import com.springboot.MovieTicketBookingSystem.entity.Screen;
import com.springboot.MovieTicketBookingSystem.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen,Long> {

  List<Screen> findByTheaterId(Long theaterId);
}
