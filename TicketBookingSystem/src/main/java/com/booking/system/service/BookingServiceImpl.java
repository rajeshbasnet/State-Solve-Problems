package com.booking.system.service;

import com.booking.system.entity.Booking;
import com.booking.system.repository.BookingRepository;
import com.booking.system.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final TicketRepository ticketRepository;
    private final BookingRepository bookingRepository;

    @Override
    @Transactional
    public int addBooking(Booking booking) throws Exception {
        var seatNumber = "A5";
        var savedBooking = bookingRepository.saveAndFlush(booking);
        int affectedRows = ticketRepository.setBookingId(savedBooking.getBookingId(), seatNumber);

        if(affectedRows == 0) {
            throw new Exception("Ticket is already booked");
        }

        return affectedRows;
    }
}