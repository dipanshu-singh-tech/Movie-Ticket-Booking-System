package com.springboot.MovieTicketBookingSystem.service;


import com.springboot.MovieTicketBookingSystem.entity.Seat;
import com.springboot.MovieTicketBookingSystem.entity.Theater;
import com.springboot.MovieTicketBookingSystem.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenService screenService;

    //addSeat

    public List<Seat> getSeatsByScreen(Long screenId)
    {
        return seatRepository.findByScreenId(screenId);
    }

    public Seat getSeatById(Long id)
    {
        return seatRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Seat not found with id: "+id));

    }
}
