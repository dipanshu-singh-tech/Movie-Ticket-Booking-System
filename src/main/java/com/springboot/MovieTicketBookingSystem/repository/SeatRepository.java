package com.springboot.MovieTicketBookingSystem.repository;

import com.springboot.MovieTicketBookingSystem.entity.Seat;
import com.springboot.MovieTicketBookingSystem.entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat,Long> {

  List<Seat> findByScreenId(Long screenId);
}
