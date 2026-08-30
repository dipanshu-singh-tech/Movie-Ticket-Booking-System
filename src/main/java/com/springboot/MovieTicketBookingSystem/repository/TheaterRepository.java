package com.springboot.MovieTicketBookingSystem.repository;

import com.springboot.MovieTicketBookingSystem.entity.Theater;
import com.springboot.MovieTicketBookingSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TheaterRepository extends JpaRepository<Theater,Long> {

  List<Theater> findByCityId(Long cityId);
}
